package com.example.botekofx;

import com.example.botekofx.db.dals.ComandaDAL;
import com.example.botekofx.db.dals.ProdutoDAL;
import com.example.botekofx.db.dals.TipoPagamentoDAL;
import com.example.botekofx.db.entidades.Comanda;
import com.example.botekofx.db.entidades.Produto;
import com.example.botekofx.db.entidades.TipoPagamento;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class FormComandaController implements Initializable {
    public TextField tfId;
    public TextField tfNumero;
    public TextField tfDescricao;
    public ComboBox<Produto> cbProduto;
    public TextField tfQuantidade;
    public ComboBox<TipoPagamento> cbTipoPagamento;
    public TableView<Comanda.Item> tabelaItens;
    public TableColumn<Comanda.Item, String> colProduto;
    public TableColumn<Comanda.Item, Number> colQuantidade;
    public TableColumn<Comanda.Item, Number> colValor;
    public Label lbTotal;
    public Label lbStatus;

    private Comanda comanda;

    public void onAdicionar(ActionEvent actionEvent) {
        Produto produto = cbProduto.getSelectionModel().getSelectedItem();
        int quantidade = lerQuantidade();
        if(produto == null || quantidade <= 0) {
            mostrarErro("Informe o produto e uma quantidade válida.");
            return;
        }
        comanda.addItem(new Comanda.Item(produto, quantidade));
        atualizarItens();
    }

    public void onRemover(ActionEvent actionEvent) {
        Comanda.Item item = tabelaItens.getSelectionModel().getSelectedItem();
        if(item != null) {
            comanda.removerItem(item);
            atualizarItens();
        }
    }

    public void onConfirmar(ActionEvent actionEvent) {
        if(!preencherDadosBasicos())
            return;
        comanda.setStatus('A');
        comanda.setTipoPagamento(null);
        comanda.setValor(calcularTotal());
        salvarComanda();
    }

    public void onFinalizar(ActionEvent actionEvent) {
        if(!preencherDadosBasicos())
            return;
        TipoPagamento tipoPagamento = cbTipoPagamento.getSelectionModel().getSelectedItem();
        if(tipoPagamento == null) {
            mostrarErro("Informe o tipo de pagamento para finalizar.");
            return;
        }
        comanda.setStatus('F');
        comanda.setTipoPagamento(tipoPagamento);
        comanda.setValor(calcularTotal());
        salvarComanda();
    }

    public void onCancelar(ActionEvent actionEvent) {
        tfNumero.getScene().getWindow().hide();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        colProduto.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().produto().getNome()));
        colQuantidade.setCellValueFactory(cell -> new SimpleIntegerProperty(cell.getValue().quantidade()));
        colValor.setCellValueFactory(cell -> new SimpleDoubleProperty(cell.getValue().produto().getPreco() * cell.getValue().quantidade()));

        cbProduto.setItems(FXCollections.observableArrayList(new ProdutoDAL().get("")));
        cbTipoPagamento.setItems(FXCollections.observableArrayList(new TipoPagamentoDAL().get("")));

        if(MenuController.comanda!=null)
            comanda = MenuController.comanda;
        else
            comanda = new Comanda();

        carregarComanda();
    }

    private void carregarComanda() {
        tfId.setText(comanda.getId() == 0 ? "" : ""+comanda.getId());
        tfNumero.setText(comanda.getNumero() == 0 ? "" : ""+comanda.getNumero());
        tfDescricao.setText(comanda.getDescricao());
        cbTipoPagamento.setValue(comanda.getTipoPagamento());
        lbStatus.setText(comanda.getStatus() == 'F' ? "Fechada" : "Aberta");
        atualizarItens();
    }

    private boolean preencherDadosBasicos() {
        try {
            if(tfNumero.getText().isEmpty() || tfDescricao.getText().isEmpty()) {
                mostrarErro("Informe o número e a descrição da comanda.");
                return false;
            }
            comanda.setNumero(Integer.parseInt(tfNumero.getText()));
            comanda.setDescricao(tfDescricao.getText());
            if(comanda.getData() == null)
                comanda.setData(LocalDate.now());
            return true;
        } catch (NumberFormatException e) {
            mostrarErro("Número da comanda inválido.");
            return false;
        }
    }

    private void salvarComanda() {
        ComandaDAL dal = new ComandaDAL();
        boolean ok;
        if(comanda.getId() == 0)
            ok = dal.gravar(comanda);
        else
            ok = dal.alterar(comanda);
        if(ok)
            tfNumero.getScene().getWindow().hide();
        else
            mostrarErro("Erro ao salvar a comanda.");
    }

    private void atualizarItens() {
        tabelaItens.setItems(FXCollections.observableArrayList(comanda.getItemList()));
        lbTotal.setText(String.format("Total: R$ %.2f", calcularTotal()));
    }

    private double calcularTotal() {
        double total = 0;
        for(Comanda.Item item : comanda.getItemList())
            total += item.produto().getPreco() * item.quantidade();
        return total;
    }

    private int lerQuantidade() {
        try {
            return Integer.parseInt(tfQuantidade.getText());
        } catch (Exception e) {
            return 0;
        }
    }

    private void mostrarErro(String mensagem) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
