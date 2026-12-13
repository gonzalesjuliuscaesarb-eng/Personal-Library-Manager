package com.library.ui;

import com.library.model.LibraryItem;
import com.library.service.Library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class MainFrame extends JFrame {
    private final Library myLib = new Library();
    private final DefaultTableModel dtm;
    private final JTable table;
    private final ItemFormPanel form;
    private final JTextField txtSearch;

    public MainFrame() {
        setTitle("Library Manager");
        setSize(850, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        form = new ItemFormPanel();
        add(form, BorderLayout.NORTH);

        String[] cols = {"Title", "Author", "Year", "Genre", "Status"};
        dtm = new DefaultTableModel(cols, 0);
        table = new JTable(dtm);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtSearch = new JTextField(10);
        JButton btnSearch = new JButton("Search");
        JButton btnClear = new JButton("Clear");
        JButton btnDelete = new JButton("Delete");
        JButton btnBorrow = new JButton("Borrow");
        JButton btnReturn = new JButton("Return");

        bottom.add(new JLabel("Search:"));
        bottom.add(txtSearch);
        bottom.add(btnSearch);
        bottom.add(btnClear);
        bottom.add(btnDelete);
        bottom.add(btnBorrow);
        bottom.add(btnReturn);

        add(bottom, BorderLayout.SOUTH);
        setLocationRelativeTo(null);
    }
}