package com.alexisbas.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class MainFrame extends JFrame {
    private JTextField txtName;
    private JTextField txtGrade1;
    private JTextField txtGrade2;
    private JTextField txtGrade3;
    private JLabel lblResult;
    private JButton btnCalculate;
    private JButton btnClear;

    public MainFrame() {
        initComponents();
    }

    // --- MÉTODOS GET PARA OBTENER DATOS (Sin lógica) ---
    public String getStudentName() { return txtName.getText().trim(); }
    public String getGrade1() { return txtGrade1.getText(); }
    public String getGrade2() { return txtGrade2.getText(); }
    public String getGrade3() { return txtGrade3.getText(); }

    // --- MÉTODOS SET PARA MOSTRAR DATOS ---
    public void setResult(String text) { lblResult.setText(text); }

    // --- MÉTODOS PARA EXPONER EVENTOS AL CONTROLADOR ---
    public void addCalculateListener(ActionListener listener) {
        btnCalculate.addActionListener(listener);
    }

    public void addClearListener(ActionListener listener) {
        btnClear.addActionListener(listener);
    }

    // --- MÉTODO PARA MOSTRAR ALERTAS DESDE EL CONTROLADOR ---
    public void showMessage(String message, String title, int type) {
        JOptionPane.showMessageDialog(this, message, title, type);
    }

    public void clearFields() {
        txtName.setText("");
        txtGrade1.setText("");
        txtGrade2.setText("");
        txtGrade3.setText("");
        lblResult.setText("---");
    }

    private void initComponents() {
        setTitle("Academic Grade Average Calculator");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(6, 2, 5, 5));

        panel.add(new JLabel("Student Name:"));
        txtName = new JTextField();
        panel.add(txtName);

        panel.add(new JLabel("Grade 1:"));
        txtGrade1 = new JTextField();
        panel.add(txtGrade1);

        panel.add(new JLabel("Grade 2:"));
        txtGrade2 = new JTextField();
        panel.add(txtGrade2);

        panel.add(new JLabel("Grade 3:"));
        txtGrade3 = new JTextField();
        panel.add(txtGrade3);

        panel.add(new JLabel("Result:"));
        lblResult = new JLabel("---");
        panel.add(lblResult);

        btnCalculate = new JButton("Calculate");
        btnClear = new JButton("Clear");

        panel.add(btnCalculate);
        panel.add(btnClear);

        add(panel);
    }
}