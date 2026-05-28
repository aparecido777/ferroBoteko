package com.example.botekofx;

import com.example.botekofx.db.dals.TipoPagamentoDAL;
import com.example.botekofx.db.entidades.TipoPagamento;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class TableTipoPagamentoController implements Initializable {
    static public TipoPagamento tipoPagamento=null;
    public TableView<TipoPagamento> tabela;
    public TableColumn colId;
    public TableColumn colDescricao;

    public void onNovoTipoPagamento(ActionEvent actionEvent) throws Exception {
        Stage stage=new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(BotekoApplication.class.getResource("formtipopagamento-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Cadastro de Tipo de Pagamento!");
        stage.setScene(scene);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
        carregarDados();
    }

    public void onFechar(ActionEvent actionEvent) {
        tabela.getParent().getScene().getWindow().hide();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colDescricao.setCellValueFactory(new PropertyValueFactory<>("descricao"));
        carregarDados();
    }

    private void carregarDados() {
        TipoPagamentoDAL dal=new TipoPagamentoDAL();
        tabela.setItems(FXCollections.observableArrayList(dal.get("")));
    }

    public void onApagar(ActionEvent actionEvent) {
        if(tabela.getSelectionModel().getSelectedItem()!=null){
            Alert alert=new Alert(Alert.AlertType.CONFIRMATION);
            alert.setContentText("Realmente deseja apagar o tipo de pagamento?");
            if(alert.showAndWait().get()== ButtonType.OK) {
                TipoPagamento tipoPagamento = tabela.getSelectionModel().getSelectedItem();
                TipoPagamentoDAL dal = new TipoPagamentoDAL();
                if (!dal.apagar(tipoPagamento)) {
                    Alert alert2 = new Alert(Alert.AlertType.ERROR);
                    alert2.setContentText("Erro ao apagar");
                    alert2.showAndWait();
                } else
                    carregarDados();
            }
        }
    }

    public void onAlterar(ActionEvent actionEvent) throws Exception{
        if(tabela.getSelectionModel().getSelectedItem()!=null) {
            tipoPagamento = tabela.getSelectionModel().getSelectedItem();
            Stage stage = new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(BotekoApplication.class.getResource("formtipopagamento-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Cadastro de Tipo de Pagamento!");
            stage.setScene(scene);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
            carregarDados();
            tipoPagamento=null;
        }
    }
}
