package com.example.botekofx;

import com.example.botekofx.db.dals.CategoriaDAL;
import com.example.botekofx.db.dals.ProdutoDAL;
import com.example.botekofx.db.entidades.Categoria;
import com.example.botekofx.db.entidades.Produto;
import com.example.botekofx.utils.MaskFieldUtil;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

public class FormProdutoController implements Initializable {

    public TextField tfNome;
    public TextField tfId;
    public TextField tfPreco;
    public TextField tfDescricao;
    public ComboBox <Categoria>cbCategoria;

    public void onConfirmar(ActionEvent actionEvent) {
        if(!tfNome.getText().isEmpty()) {
            ProdutoDAL dal=new ProdutoDAL();
            String spreco=tfPreco.getText();
            spreco=spreco.replace(",",".");
            Produto produto=new Produto(tfNome.getText(),tfDescricao.getText(),Double.parseDouble(spreco),
                    cbCategoria.getSelectionModel().getSelectedItem());
            if(TableProdutoController.produto==null) {
                if (!dal.gravar(produto)) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setContentText("Erro ao cadastrar");
                    alert.showAndWait();
                } else
                    tfNome.getScene().getWindow().hide();
            }
            else{
                produto.setId(Integer.parseInt(tfId.getText()));
                if (!dal.alterar(produto)) {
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
        MaskFieldUtil.monetaryField(tfPreco);
        carregarCategorias();
        if (TableProdutoController.produto!=null){
            Produto produto=TableProdutoController.produto;
            tfNome.setText(produto.getNome());
            tfId.setText(""+produto.getId());
            tfDescricao.setText(produto.getDescricao());
            tfPreco.setText(String.format(Locale.US,"%.2f",produto.getPreco()));
            cbCategoria.setValue(produto.getCategoria());
        }
    }

    private void carregarCategorias() {
        CategoriaDAL dal=new CategoriaDAL();
        List<Categoria> categoriaList=dal.get("");
        cbCategoria.setItems(FXCollections.observableArrayList(categoriaList));
    }
}
