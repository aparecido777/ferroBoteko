package com.example.botekofx.db.dals;

import com.example.botekofx.db.entidades.TipoPagamento;
import com.example.botekofx.db.util.IDAL;
import com.example.botekofx.db.util.SingletonDB;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class TipoPagamentoDAL implements IDAL<TipoPagamento> {
    @Override
    public boolean gravar(TipoPagamento entidade) {
        String sql="INSERT INTO tipo_pagamento (tpg_descr) VALUES ('#1')";
        sql=sql.replace("#1",entidade.getDescricao());
        return SingletonDB.getConexao().manipular(sql);
    }

    @Override
    public boolean alterar(TipoPagamento entidade) {
        String sql="UPDATE tipo_pagamento SET tpg_descr='#1' WHERE tpg_id=#2";
        sql=sql.replace("#1",entidade.getDescricao());
        sql=sql.replace("#2",""+entidade.getId());
        return SingletonDB.getConexao().manipular(sql);
    }

    @Override
    public boolean apagar(TipoPagamento entidade) {
        return SingletonDB.getConexao().manipular("DELETE FROM tipo_pagamento WHERE tpg_id="+entidade.getId());
    }

    @Override
    public TipoPagamento get(int id) {
        TipoPagamento tipoPagamento=null;
        String sql="SELECT * FROM tipo_pagamento WHERE tpg_id="+id;
        ResultSet rs=SingletonDB.getConexao().consultar(sql);
        try{
            if(rs.next()){
                 tipoPagamento=new TipoPagamento(rs.getInt("tpg_id"),rs.getString("tpg_descr"));
            }
        }catch (Exception e){}
        return tipoPagamento;
    }

    @Override
    public List<TipoPagamento> get(String filtro) {
        List <TipoPagamento> tipoPagamentoList=new ArrayList();
        String sql="SELECT * FROM tipo_pagamento";
        if(!filtro.isEmpty())
            sql+=" WHERE "+filtro;
        ResultSet rs=SingletonDB.getConexao().consultar(sql);
        try{
            while (rs.next()){
                tipoPagamentoList.add(new TipoPagamento(rs.getInt("tpg_id"),rs.getString("tpg_descr")));
            }
        }catch (Exception e){}
        return tipoPagamentoList;
    }
}
