package com.example.botekofx;

import com.example.botekofx.db.dals.ComandaDAL;
import com.example.botekofx.db.entidades.Comanda;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.event.Event;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class MenuController implements Initializable {
    static public Comanda comanda=null;
    public ListView <Comanda>lvComandas;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        carregarComandasEmAberto();
    }

    private void carregarComandasEmAberto() {
        ComandaDAL dal=new ComandaDAL();
        List<Comanda> comandaList=dal.get("com_status='A'");
        lvComandas.setItems(FXCollections.observableArrayList(comandaList));
    }

    public void onProduto(ActionEvent actionEvent) throws Exception{
        Stage stage=new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(BotekoApplication.class.getResource("tableproduto-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Relação de Produtos!");
        stage.setScene(scene);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
    }

    public void onCategoria(ActionEvent actionEvent) throws Exception {
        Stage stage=new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(BotekoApplication.class.getResource("tablecategoria-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Relação de Categorias!");
        stage.setScene(scene);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
    }

    public void onTipoPagamento(ActionEvent actionEvent) throws Exception {
        Stage stage=new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(BotekoApplication.class.getResource("tabletipopagamento-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Relação de Tipos de Pagamento!");
        stage.setScene(scene);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
    }

    public void onNovaComanda(ActionEvent actionEvent) throws Exception {
        comanda=null;
        abrirFormComanda("Nova Comanda!");
        carregarComandasEmAberto();
    }

    public void onAbrirComanda(Event event) throws Exception {
        if(lvComandas.getSelectionModel().getSelectedItem()!=null) {
            comanda=lvComandas.getSelectionModel().getSelectedItem();
            abrirFormComanda("Atualizar Comanda!");
            comanda=null;
            carregarComandasEmAberto();
        }
    }

    private void abrirFormComanda(String titulo) throws Exception {
        Stage stage=new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(BotekoApplication.class.getResource("formcomanda-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle(titulo);
        stage.setScene(scene);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
    }

    public void onFechar(ActionEvent actionEvent) {
        Platform.exit();
    }
}
