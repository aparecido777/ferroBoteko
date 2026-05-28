package com.example.botekofx;

import com.example.botekofx.db.dals.TipoPagamentoDAL;
import com.example.botekofx.db.entidades.TipoPagamento;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class FormTipoPagamentoController implements Initializable {
    public TextField tfId;
    public TextField tfDescricao;

    public void onConfirmar(ActionEvent actionEvent) {
        if(!tfDescricao.getText().isEmpty()) {
            TipoPagamentoDAL dal=new TipoPagamentoDAL();
            TipoPagamento tipoPagamento=new TipoPagamento(tfDescricao.getText());
            if(TableTipoPagamentoController.tipoPagamento==null) {
                if (!dal.gravar(tipoPagamento)) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setContentText("Erro ao cadastrar");
                    alert.showAndWait();
                } else
                    tfDescricao.getScene().getWindow().hide();
            }
            else{
                tipoPagamento.setId(Integer.parseInt(tfId.getText()));
                if (!dal.alterar(tipoPagamento)) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setContentText("Erro ao alterar");
                    alert.showAndWait();
                } else
                    tfDescricao.getScene().getWindow().hide();
            }
        }
    }

    public void onCancelar(ActionEvent actionEvent) {
        tfDescricao.getScene().getWindow().hide();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        if (TableTipoPagamentoController.tipoPagamento!=null){
            TipoPagamento tipoPagamento=TableTipoPagamentoController.tipoPagamento;
            tfDescricao.setText(tipoPagamento.getDescricao());
            tfId.setText(""+tipoPagamento.getId());
        }
    }
}
