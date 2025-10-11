package com.br.pdvfrontend.view;

import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;

public class MainApp {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception e) {
            e.printStackTrace();
        }
        SwingUtilities.invokeLater(PessoaList::new);
    }
}
