package com.alexisbas;


import com.alexisbas.model.GradeManager;
import com.alexisbas.controller.GradeController;
import com.alexisbas.view.MainFrame;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        GradeManager model = new GradeManager();
        MainFrame view = new MainFrame();

        // El controlador une las piezas
        new GradeController(view, model);

        // Iniciamos
        view.setVisible(true);        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
       
    }
}