package com.alexisbas.controller;

import com.alexisbas.model.GradeManager;
import com.alexisbas.view.MainFrame;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GradeController implements ActionListener {
    private final MainFrame view;
    private final GradeManager model;

    public GradeController(MainFrame view, GradeManager model) {
        this.view = view;
        this.model = model;

        // Conectamos los listeners de la vista con este controlador
        this.view.addCalculateListener(this);
        this.view.addClearListener(e -> handleClear());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Al hacer clic en "Calculate", ejecutamos la lógica
        calculate();
    }

    private void calculate() {
        try {
            // 1. Obtener datos de la vista (Getters)
            String name = view.getStudentName();
            String s1 = view.getGrade1();
            String s2 = view.getGrade2();
            String s3 = view.getGrade3();

            // 2. Validaciones de Negocio (Ahora viven en el controlador o modelo)
            if (name.isEmpty() || !name.matches("[a-zA-Z ]+")) {
                view.showMessage("Enter a valid name", "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            double g1 = Double.parseDouble(s1);
            double g2 = Double.parseDouble(s2);
            double g3 = Double.parseDouble(s3);

            if (g1 < 0 || g1 > 20 || g2 < 0 || g2 > 20 || g3 < 0 || g3 > 20) {
                view.showMessage("Grades must be between 0 and 20", "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // 3. Llamada al Modelo (Lógica pura)
            double average = model.calculateAverage(g1, g2, g3);
            String status = model.determineStatus(average);

            // 4. Actualizar la Vista (Setter)
            String resultText = String.format("%s - Promedio: %.2f (%s)", name, average, status);
            view.setResult(resultText);

        } catch (NumberFormatException ex) {
            view.showMessage("Please enter valid numeric grades", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleClear() {
        view.clearFields();
    }
}