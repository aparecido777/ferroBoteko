package com.example.botekofx;

import com.example.botekofx.db.dals.CategoriaDAL;
import com.example.botekofx.db.entidades.Categoria;
import javafx.application.Platform;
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

public class TableCategoriaController implements Initializable {
    static public Categoria categoria=null;
    public TableView <Categoria>tabela;
    public TableColumn colId;
    public TableColumn colNome;

    public void onNovaCategoria(ActionEvent actionEvent) throws Exception {
        Stage stage=new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(BotekoApplication.class.getResource("formcategoria-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Cadastro de Categoria!");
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
        //preparar a tabela
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));

        carregarDados();
    }

    private void carregarDados() {
        CategoriaDAL dal=new CategoriaDAL();
        tabela.setItems(FXCollections.observableArrayList(dal.get("")));
    }

    public void onApagar(ActionEvent actionEvent) {
        if(tabela.getSelectionModel().getSelectedItem()!=null){
            Alert alert=new Alert(Alert.AlertType.CONFIRMATION);
            alert.setContentText("Realmente deseja apagar a categoria?");
            if(alert.showAndWait().get()== ButtonType.OK) {
                Categoria categoria = tabela.getSelectionModel().getSelectedItem();
                CategoriaDAL dal = new CategoriaDAL();
                if (!dal.apagar(categoria)) {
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
            categoria = tabela.getSelectionModel().getSelectedItem();
            Stage stage = new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(BotekoApplication.class.getResource("formcategoria-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Cadastro de Categoria!");
            stage.setScene(scene);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
            carregarDados();
            categoria=null;
        }
    }
}
