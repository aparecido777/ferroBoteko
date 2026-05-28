package com.example.botekofx;

import com.example.botekofx.db.dals.CategoriaDAL;
import com.example.botekofx.db.dals.ProdutoDAL;
import com.example.botekofx.db.entidades.Categoria;
import com.example.botekofx.db.entidades.Produto;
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

public class TableProdutoController implements Initializable {
    static public Produto produto=null;
    public TableView <Produto>tabela;
    public TableColumn colId;
    public TableColumn colNome;
    public TableColumn colCategoria;
    public TableColumn colPreco;

    public void onNovoProduto(ActionEvent actionEvent) throws Exception {
        Stage stage=new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(BotekoApplication.class.getResource("formproduto-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Cadastro de Produto!");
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
        colCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));
        colPreco.setCellValueFactory(new PropertyValueFactory<>("preco"));

        carregarDados();
    }

    private void carregarDados() {
        ProdutoDAL dal=new ProdutoDAL();
        tabela.setItems(FXCollections.observableArrayList(dal.get("")));
    }

    public void onApagar(ActionEvent actionEvent) {
        if(tabela.getSelectionModel().getSelectedItem()!=null){
            Alert alert=new Alert(Alert.AlertType.CONFIRMATION);
            alert.setContentText("Realmente deseja apagar o produto?");
            if(alert.showAndWait().get()== ButtonType.OK) {
                Produto produto = tabela.getSelectionModel().getSelectedItem();
                ProdutoDAL dal = new ProdutoDAL();
                if (!dal.apagar(produto)) {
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
            produto = tabela.getSelectionModel().getSelectedItem();
            Stage stage = new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(BotekoApplication.class.getResource("formproduto-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Cadastro de Produto!");
            stage.setScene(scene);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
            carregarDados();
            produto=null;
        }
    }
}
