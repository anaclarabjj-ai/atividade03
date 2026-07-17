/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Adm
 */

import java.sql.PreparedStatement;
import java.sql.Connection;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;


public class ProdutosDAO {
    
    Connection conn;
    PreparedStatement prep;
    ResultSet resultset;
    ArrayList<ProdutosDTO> listagem = new ArrayList<>();
    
          
        public boolean salvar(ProdutosDTO produto){
        conn = new conectaDAO().connectDB();
    try{

        String sql = "INSERT  produtos(nome,valor,status) VALUES(?,?,?)";

        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setString(1, produto.getNome());
        stmt.setDouble(2, produto.getValor());
        stmt.setString(3, produto.getStatus());

        stmt.execute();
        stmt.close();
        conn.close();
        return true;
   
      } catch(Exception e){
       e.printStackTrace();         
       return false;
      }
        }
         public ArrayList<ProdutosDTO> listaProdutosDTO(){
         return listagem;
       
     }
   }