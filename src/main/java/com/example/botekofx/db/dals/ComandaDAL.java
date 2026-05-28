package com.example.botekofx.db.dals;



import com.example.botekofx.db.entidades.Comanda;
import com.example.botekofx.db.util.IDAL;
import com.example.botekofx.db.util.SingletonDB;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ComandaDAL implements IDAL<Comanda> {

    @Override
    public boolean gravar(Comanda entidade) {
        String sql= """
                INSERT INTO comanda(
                	com_numero, com_data, com_desc, com_valor, com_status, tpg_id)
                	VALUES (#1, '#2', '#3', #4, '#5', #6);
                """;
        sql=sql.replace("#1",""+entidade.getNumero());
        sql=sql.replace("#2",entidade.getData().toString());
        sql=sql.replace("#3",entidade.getDescricao());
        sql=sql.replace("#4",""+entidade.getValor());
        sql=sql.replace("#5",""+entidade.getStatus());
        sql=sql.replace("#6",entidade.getTipoPagamento()==null ? "NULL" : ""+entidade.getTipoPagamento().getId());
        if(SingletonDB.getConexao().manipular(sql)){
            int idComanda=SingletonDB.getConexao().getMaxPK("comanda","com_id");
            entidade.setId(idComanda);
            //gravar os itens
            for(Comanda.Item item : entidade.getItemList()){
                String sql2="INSERT INTO item (com_id, prod_id, it_quantidade) VALUES (#1, #2, #3)";
                sql2=sql2.replace("#1",""+idComanda);
                sql2=sql2.replace("#2", ""+item.produto().getId());
                sql2=sql2.replace("#3",""+item.quantidade());
                SingletonDB.getConexao().manipular(sql2);
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean alterar(Comanda entidade) {
        String sql= """
                UPDATE comanda
                SET com_numero=#1, com_data='#2', com_desc='#3', com_valor=#4, com_status='#5', tpg_id=#6
                WHERE com_id=#7
                """;
        sql=sql.replace("#1",""+entidade.getNumero());
        sql=sql.replace("#2",entidade.getData().toString());
        sql=sql.replace("#3",entidade.getDescricao());
        sql=sql.replace("#4",""+entidade.getValor());
        sql=sql.replace("#5",""+entidade.getStatus());
        sql=sql.replace("#6",entidade.getTipoPagamento()==null ? "NULL" : ""+entidade.getTipoPagamento().getId());
        sql=sql.replace("#7",""+entidade.getId());
        if(SingletonDB.getConexao().manipular(sql)){
            SingletonDB.getConexao().manipular("DELETE FROM item WHERE com_id="+entidade.getId());
            //gravar novamente todos os itens
            for(Comanda.Item item : entidade.getItemList()){
                String sql2="INSERT INTO item (com_id, prod_id, it_quantidade) VALUES (#1, #2, #3)";
                sql2=sql2.replace("#1",""+entidade.getId());
                sql2=sql2.replace("#2", ""+item.produto().getId());
                sql2=sql2.replace("#3",""+item.quantidade());
                SingletonDB.getConexao().manipular(sql2);
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean apagar(Comanda entidade) {
        String sql="DELETE FROM item WHERE com_id = "+entidade.getId();
        SingletonDB.getConexao().manipular(sql);
        sql="DELETE FROM comanda WHERE com_id = "+entidade.getId();
        return SingletonDB.getConexao().manipular(sql);
    }

    @Override
    public Comanda get(int id) {
        Comanda comanda=null;
        String sql="SELECT * FROM comanda WHERE com_id="+id;
        ResultSet rs=SingletonDB.getConexao().consultar(sql);
        try {
            if (rs.next()) {
                comanda=new Comanda(rs.getInt("com_id"),rs.getInt("com_numero"),
                        rs.getDate("com_data").toLocalDate(), rs.getString("com_desc"),
                        rs.getDouble("com_valor"),rs.getString("com_status").charAt(0),null);
                int idTp=0;
                try {
                    idTp = rs.getInt("tpg_id");
                }
                catch (Exception e){ }
                if(idTp!=0){
                    comanda.setTipoPagamento(new TipoPagamentoDAL().get(idTp));
                }
                //carregar os itens
                String sql2="SELECT * FROM item WHERE com_id="+id;
                ResultSet rs2=SingletonDB.getConexao().consultar(sql2);
                while(rs2.next()){
                    Comanda.Item item=new Comanda.Item(new ProdutoDAL().get(rs2.getInt("prod_id")),rs2.getInt("it_quantidade"));
                    comanda.addItem(item);
                }
            }
        }catch (Exception e){
            System.out.println(e);
        }
        return comanda;
    }

    @Override
    public List<Comanda> get(String filtro) {
        List<Comanda> comandaList=new ArrayList<>();
        Comanda comanda=null;
        String sql="SELECT * FROM comanda";
        if(!filtro.isEmpty())
            sql+= " WHERE "+filtro;
        ResultSet rs=SingletonDB.getConexao().consultar(sql);
        try {
            while (rs.next()) {
                comanda=new Comanda(rs.getInt("com_id"),rs.getInt("com_numero"),
                        rs.getDate("com_data").toLocalDate(), rs.getString("com_desc"),
                        rs.getDouble("com_valor"),rs.getString("com_status").charAt(0),null);
                int idTp=0;
                try {
                    idTp = rs.getInt("tpg_id");
                }
                catch (Exception e){ }
                if(idTp!=0){
                    comanda.setTipoPagamento(new TipoPagamentoDAL().get(idTp));
                }
                //carregar os itens
                String sql2="SELECT * FROM item WHERE com_id="+comanda.getId();
                ResultSet rs2=SingletonDB.getConexao().consultar(sql2);
                while(rs2.next()){
                    Comanda.Item item=new Comanda.Item(new ProdutoDAL().get(rs2.getInt("prod_id")),rs2.getInt("it_quantidade"));
                    comanda.addItem(item);
                }
                comandaList.add(comanda);
            }
        }catch (Exception e){
            System.out.println(e);
        }
        return comandaList;
    }
}
