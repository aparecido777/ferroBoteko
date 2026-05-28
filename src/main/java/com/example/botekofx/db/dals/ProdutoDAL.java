package com.example.botekofx.db.dals;



import com.example.botekofx.db.entidades.Produto;
import com.example.botekofx.db.util.IDAL;
import com.example.botekofx.db.util.SingletonDB;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAL implements IDAL<Produto> {
    @Override
    public boolean gravar(Produto entidade) {
        String sql="INSERT INTO produto (prod_nome, prod_preco, prod_descr, cat_id) VALUES ('#1',#2,'#3',#4)";
        sql=sql.replace("#1",entidade.getNome());
        sql=sql.replace("#2",""+entidade.getPreco());
        sql=sql.replace("#3",entidade.getDescricao());
        sql=sql.replace("#4",""+entidade.getCategoria().getId());
        return SingletonDB.getConexao().manipular(sql);
    }

    @Override
    public boolean alterar(Produto entidade) {
        String sql="UPDATE produto SET prod_nome='#1', prod_preco=#2, prod_descr='#3', cat_id=#4 WHERE prod_id=#5";
        sql=sql.replace("#1",entidade.getNome());
        sql=sql.replace("#2",""+entidade.getPreco());
        sql=sql.replace("#3",entidade.getDescricao());
        sql=sql.replace("#4",""+entidade.getCategoria().getId());
        sql=sql.replace("#5",""+entidade.getId());
        return SingletonDB.getConexao().manipular(sql);
    }

    @Override
    public boolean apagar(Produto entidade) {
        return SingletonDB.getConexao().manipular("DELETE FROM produto WHERE prod_id="+entidade.getId());
    }

    @Override
    public Produto get(int id) {
        Produto produto=null;
        String sql="SELECT * FROM produto WHERE prod_id="+id;
        ResultSet rs=SingletonDB.getConexao().consultar(sql);
        try{
            if(rs.next()){
                 produto=new Produto(rs.getInt("prod_id"),rs.getString("prod_nome"),rs.getString("prod_descr"),
                         rs.getDouble("prod_preco"),new CategoriaDAL().get(rs.getInt("cat_id")));
            }
        }catch (Exception e){}
        return produto;
    }

    @Override
    public List<Produto> get(String filtro) {
        List <Produto> produtoList=new ArrayList();
        String sql="SELECT * FROM produto";
        if(!filtro.isEmpty())
            sql+=" WHERE "+filtro;
        ResultSet rs=SingletonDB.getConexao().consultar(sql);
        try{
            while (rs.next()){
                produtoList.add(new Produto(rs.getInt("prod_id"),rs.getString("prod_nome"),rs.getString("prod_descr"),
                        rs.getDouble("prod_preco"),new CategoriaDAL().get(rs.getInt("cat_id"))));
            }
        }catch (Exception e){}
        return produtoList;
    }
}
