package com.library.ui;

import com.library.model.Book;
import com.library.model.LibraryItem;
import com.library.model.Magazine;
import com.library.service.Library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class MainFrame extends JFrame {
    private final Library myLib = new Library();
    private final DefaultTableModel dtm;
    private final JTable table;
    private final ItemFormPanel form;
    private final JTextField txtSearch;
    private int editId = -1;

    public MainFrame() {
        setTitle("Library Manager");
        setSize(850, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        setupMenu();

        form = new ItemFormPanel();
        form.setOnSave(this::saveItem);
        add(form, BorderLayout.NORTH);

        String[] cols = {"Title", "Author", "Year", "Genre", "Status"};
        dtm = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(dtm);
        table.setAutoCreateRowSorter(true);

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    LibraryItem item = getSelected();
                    if (item != null) {
                        JOptionPane.showMessageDialog(MainFrame.this, item.getDetails(), "Details", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            }
        });

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtSearch = new JTextField(10);
        JButton btnSearch = new JButton("Search");
        btnSearch.addActionListener(ignored -> refreshTable(myLib.search(txtSearch.getText())));

        JButton btnClear = new JButton("Clear");
        btnClear.addActionListener(ignored -> { txtSearch.setText(""); refreshTable(myLib.getAll()); });

        JButton btnEdit = new JButton("Edit Selected");
        btnEdit.addActionListener(ignored -> editItem());

        JButton btnDelete = new JButton("Delete");
        btnDelete.addActionListener(ignored -> deleteItem());

        JButton btnBorrow = new JButton("Borrow");
        btnBorrow.addActionListener(ignored -> borrowItem());

        JButton btnReturn = new JButton("Return");
        btnReturn.addActionListener(ignored -> returnItem());

        bottom.add(new JLabel("Search:"));
        bottom.add(txtSearch);
        bottom.add(btnSearch);
        bottom.add(btnClear);
        bottom.add(btnEdit);
        bottom.add(btnDelete);
        bottom.add(btnBorrow);
        bottom.add(btnReturn);

        add(bottom, BorderLayout.SOUTH);
        setLocationRelativeTo(null);
    }

    private void setupMenu() {
        JMenuBar bar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");

        fileMenu.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createRaisedBevelBorder(),
                BorderFactory.createEmptyBorder(2, 8, 2, 8)
        ));

        JMenuItem saveItem = new JMenuItem("Save File");
        saveItem.addActionListener(ignored -> saveLibrary());
        fileMenu.add(saveItem);

        JMenuItem loadItem = new JMenuItem("Load File");
        loadItem.addActionListener(ignored -> loadLibrary());
        fileMenu.add(loadItem);

        fileMenu.addSeparator();

        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(ignored -> System.exit(0));
        fileMenu.add(exitItem);

        bar.add(fileMenu);
        setJMenuBar(bar);
    }

    private void refreshTable(ArrayList<LibraryItem> list) {
        dtm.setRowCount(0);
        for (LibraryItem item : list) {
            String status = item.isBorrowed() ? "Borrowed by " + item.getBorrower() : "Available";
            Object[] row = {item.getTitle(), item.getAuthorOrIssue(), item.getYear(), item.getGenre(), status};
            dtm.addRow(row);
        }
    }

    private void saveItem() {
        try {
            String type = form.getSelectedType();
            String title = form.getTitleInput();
            String author = form.getAuthorInput();
            String genre = form.getGenreInput();
            int year = Integer.parseInt(form.getYearInput());

            LibraryItem newItem;
            if (type.equals("Book")) {
                newItem = new Book(title, author, genre, year);
            } else {
                newItem = new Magazine(title, Integer.parseInt(author), year);
            }

            if (editId != -1) {
                myLib.update(editId, newItem);
                editId = -1;
                form.setButtonText("Add Item");
            } else {
                myLib.add(newItem);
            }

            refreshTable(myLib.getAll());
            form.clear();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Year and Issue must be whole numbers!", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private LibraryItem getSelected() {
        int viewRow = table.getSelectedRow();
        if (viewRow == -1) return null;
        int modelRow = table.convertRowIndexToModel(viewRow);
        String selectedTitle = (String) dtm.getValueAt(modelRow, 0);
        for (LibraryItem item : myLib.getAll()) {
            if (item.getTitle().equals(selectedTitle)) return item;
        }
        return null;
    }

    private void editItem() {
        LibraryItem item = getSelected();
        if (item == null) {
            JOptionPane.showMessageDialog(this, "Please select an item to edit.");
            return;
        }

        editId = item.getId();
        form.setFormData(item.getType(), item.getTitle(), item.getAuthorOrIssue(), String.valueOf(item.getYear()), item.getGenre());
        form.setButtonText("Save Changes");
    }

    private void deleteItem() {
        LibraryItem item = getSelected();
        if (item == null) {
            JOptionPane.showMessageDialog(this, "Please select an item first.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete \"" + item.getTitle() + "\"?");
        if (confirm == JOptionPane.YES_OPTION) {
            myLib.remove(item.getId());
            refreshTable(myLib.getAll());
        }
    }

    private void borrowItem() {
        LibraryItem item = getSelected();
        if (item == null) {
            JOptionPane.showMessageDialog(this, "Please select an item first.");
            return;
        }
        if (item.isBorrowed()) {
            JOptionPane.showMessageDialog(this, "This item is already borrowed by " + item.getBorrower());
            return;
        }
        String name = JOptionPane.showInputDialog(this, "Enter borrower's name:");
        if (name != null && !name.trim().isEmpty()) {
            if (item.borrow(name)) refreshTable(myLib.getAll());
        }
    }

    private void returnItem() {
        LibraryItem item = getSelected();
        if (item == null) {
            JOptionPane.showMessageDialog(this, "Please select an item first.");
            return;
        }
        if (!item.isBorrowed()) {
            JOptionPane.showMessageDialog(this, "This item is not borrowed.");
            return;
        }
        item.returnItem();
        refreshTable(myLib.getAll());
    }

    private void saveLibrary() {
        JFileChooser fc = new JFileChooser();
        if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                myLib.save(fc.getSelectedFile());
                JOptionPane.showMessageDialog(this, "Saved successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error saving: " + ex.getMessage());
            }
        }
    }

    private void loadLibrary() {
        JFileChooser fc = new JFileChooser();
        if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                myLib.load(fc.getSelectedFile());
                refreshTable(myLib.getAll());
                JOptionPane.showMessageDialog(this, "Loaded successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error loading: " + ex.getMessage());
            }
        }
    }
}