package com.library.ui;

import javax.swing.*;
import java.awt.*;

public class ItemFormPanel extends JPanel {
    private final JComboBox<String> comboType;
    private final JTextField txtTitle;
    private final JTextField txtAuthor;
    private final JTextField txtYear;
    private final JComboBox<String> comboGenre;
    private final JButton btnSave;

    public ItemFormPanel() {
        setLayout(new GridLayout(3, 1));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        comboType = new JComboBox<>(new String[]{"Book", "Magazine"});
        txtTitle = new JTextField(15);
        txtAuthor = new JTextField(15);
        txtYear = new JTextField(6);
        comboGenre = new JComboBox<>(new String[]{"Fiction", "Non-Fiction", "Sci-Fi", "Mystery", "Biography"});
        btnSave = new JButton("Add Item");

        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        row1.add(new JLabel("Type:"));
        row1.add(comboType);
        row1.add(new JLabel("Title:"));
        row1.add(txtTitle);
        row1.add(new JLabel("Year:"));
        row1.add(txtYear);

        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        row2.add(new JLabel("Author/Issue:"));
        row2.add(txtAuthor);
        row2.add(new JLabel("Genre:"));
        row2.add(comboGenre);

        JPanel row3 = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        row3.add(btnSave);

        add(row1);
        add(row2);
        add(row3);
    }

    public void setOnSave(Runnable action) {
        btnSave.addActionListener(ignored -> action.run());
    }

    public String getSelectedType() { return (String) comboType.getSelectedItem(); }
    public String getTitleInput() { return txtTitle.getText(); }
    public String getAuthorInput() { return txtAuthor.getText(); }
    public String getYearInput() { return txtYear.getText(); }
    public String getGenreInput() { return (String) comboGenre.getSelectedItem(); }

    public void setFormData(String type, String title, String author, String year, String genre) {
        comboType.setSelectedItem(type);
        txtTitle.setText(title);
        txtAuthor.setText(author);
        txtYear.setText(year);
        comboGenre.setSelectedItem(genre);
    }

    public void setButtonText(String text) { btnSave.setText(text); }

    public void clear() {
        txtTitle.setText("");
        txtAuthor.setText("");
        txtYear.setText("");
    }
}