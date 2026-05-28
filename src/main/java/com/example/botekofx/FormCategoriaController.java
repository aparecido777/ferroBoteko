package com.example.botekofx;

import com.example.botekofx.db.dals.CategoriaDAL;
import com.example.botekofx.db.entidades.Categoria;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class FormCategoriaController implements Initializable {

    public TextField tfNome;

    public TextField tfId;

    public void onConfirmar(ActionEvent actionEvent) {
        if(!tfNome.getText().isEmpty()) {
            CategoriaDAL dal=new CategoriaDAL();
            Categoria categoria=new Categoria(tfNome.getText());
            if(TableCategoriaController.categoria==null) {
                if (!dal.gravar(categoria)) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setContentText("Erro ao cadastrar");
                    alert.showAndWait();
                } else
                    tfNome.getScene().getWindow().hide();
            }
            else{
                categoria.setId(Integer.parseInt(tfId.getText()));
                if (!dal.alterar(categoria)) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setContentText("Erro ao alterar");
                    alert.showAndWait();
                } else
                    tfNome.getScene().getWindow().hide();
            }
        }
    }

    public void onCancelar(ActionEvent actionEvent) {
        //tfNome.setText("");
        tfNome.getScene().getWindow().hide();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        if (TableCategoriaController.categoria!=null){
            Categoria categoria=TableCategoriaController.categoria;
            tfNome.setText(categoria.getNome());
            tfId.setText(""+categoria.getId());
        }
    }
}
