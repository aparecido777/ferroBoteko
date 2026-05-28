package com.example.botekofx.db.entidades;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Comanda {
    private int id;
    private int numero;
    private LocalDate data;
    private String descricao;
    private double valor;
    private char status;
    private TipoPagamento tipoPagamento;
    private List<Item> itemList;

    public static record Item(Produto produto, int quantidade){}

//    public static class Item{
//        private Produto produto;
//        private int quantidade;
//
//        public Item(Produto produto, int quantidade) {
//            this.produto = produto;
//            this.quantidade = quantidade;
//        }
//
//        public Produto getProduto() {
//            return produto;
//        }
//
//
//        public int getQuantidade() {
//            return quantidade;
//        }
//
//    }

    public Comanda(int id, int numero, LocalDate data, String descricao, double valor,
                   char status, TipoPagamento tipoPagamento) {
        this.id = id;
        this.numero = numero;
        this.data = data;
        this.descricao = descricao;
        this.valor = valor;
        this.status = status;
        this.tipoPagamento = tipoPagamento;
        itemList=new ArrayList();
    }

    public Comanda(int numero, LocalDate data, String descricao, double valor, char status, TipoPagamento tipoPagamento) {
        this(0,numero,data,descricao,valor,status,tipoPagamento);
    }

    public Comanda(int numero, LocalDate data, String descricao) {
        this(0,numero,data,descricao,0,'A',null);
    }

    public Comanda() {
        this(0,0,LocalDate.now(),"",0,'0',null);
    }

    public boolean addItem(Item itemNovo){
        for (int i = 0; i < itemList.size(); i++){
            Item item = itemList.get(i);
            if(item.produto().getId()==itemNovo.produto().getId()){
                Item itemAlterado=new Item(item.produto(),item.quantidade()+itemNovo.quantidade());
                itemList.set(i,itemAlterado);
                return true;
            }
        }
        itemList.add(itemNovo);
        return true;
    }

    public void removerItem(Item item) {
        itemList.remove(item);
    }

    public void limparItens() {
        itemList.clear();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public char getStatus() {
        return status;
    }

    public void setStatus(char status) {
        this.status = status;
    }

    public TipoPagamento getTipoPagamento() {
        return tipoPagamento;
    }

    public void setTipoPagamento(TipoPagamento tipoPagamento) {
        this.tipoPagamento = tipoPagamento;
    }

    public List<Item> getItemList() {
        return itemList;
    }

    @Override
    public String toString() {
        return ""+this.numero;
    }
}
