package com.example.botekofx;

import com.example.botekofx.db.util.SingletonDB;
import javafx.application.Application;

import javax.swing.*;

public class Launcher {
    public static void main(String[] args) {
        if(SingletonDB.conectar())
            Application.launch(BotekoApplication.class, args);
        else
            JOptionPane.showMessageDialog(null,
                    "Erro ao acessao do banco de dados\n"+
                            SingletonDB.getConexao().getMensagemErro());
    }
}
