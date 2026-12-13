package com.library.ui;

import javax.swing.*;
import java.awt.*;

public class ItemFormPanel extends JPanel {
    private final JTextField txtTitle;
    private final JTextField txtAuthor;
    private final JTextField txtYear;
    private final JComboBox<String> comboGenre;
    private final JButton btnSave;

    public ItemFormPanel() {
        setLayout(new GridLayout(2, 1));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        txtTitle = new JTextField(15);
        txtAuthor = new JTextField(15);
        txtYear = new JTextField(6);
        comboGenre = new JComboBox<>(new String[]{"Fiction", "Non-Fiction", "Sci-Fi", "Mystery", "Biography"});
        btnSave = new JButton("Add Book");

        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        row1.add(new JLabel("Title:"));
        row1.add(txtTitle);
        row1.add(new JLabel("Author/Issue:"));
        row1.add(txtAuthor);
        row1.add(new JLabel("Year:"));
        row1.add(txtYear);

        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        row2.add(new JLabel("Genre:"));
        row2.add(comboGenre);
        row2.add(new JLabel("   "));
        row2.add(btnSave);

        add(row1);
        add(row2);
    }
}