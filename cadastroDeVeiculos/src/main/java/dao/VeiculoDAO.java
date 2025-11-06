package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import models.Veiculo;
import util.Conexao;

public class VeiculoDAO {
    
    private Connection conn;
    
    public VeiculoDAO() {
        this.conn = new Conexao().conectar();
    }
    
    public Veiculo salvar (Veiculo veiculo){
        try{
            PreparedStatement stmt = conn.prepareStatement
            ("INSERT INTO Veiculo(nome, modelo, marca, ano, placa) values (?,?,?,?,?)"
            , Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, veiculo.getNome());
            stmt.setString(2, veiculo.getModelo());
            stmt.setString(3, veiculo.getMarca());
            stmt.setInt(4, veiculo.getAno());
            stmt.setString(5, veiculo.getPlaca());
            stmt.execute();
            ResultSet rs = stmt.getGeneratedKeys();
            if(rs.next()){
                veiculo.setId(rs.getInt(1));
            }
            else{
                veiculo.setId(-1);
            }
        }
        catch(SQLException ex) {
            ex.printStackTrace();
        }
        return veiculo;
    }
    
    public void editar(Veiculo veiculo){   //update em veiculo
        try{
            PreparedStatement stmt = conn.prepareStatement
            ("UPDATE veiculo SET nome = ?, modelo = ?, marca = ?, ano = ?, placa = ?" +
            "WHERE id = ?");
            stmt.setString(1, veiculo.getNome());
            stmt.setString(2, veiculo.getModelo());
            stmt.setString(3, veiculo.getMarca());
            stmt.setInt(4, veiculo.getAno());
            stmt.setString(5, veiculo.getPlaca());
            stmt.setInt(6, veiculo.getId());
            stmt.executeUpdate();
        }
        catch(SQLException ex){
            ex.printStackTrace();
        }
    }
    
    public int excluir(int id){  //exclui veiculo por ID
        int verif = 0;
        try{
            PreparedStatement stmt = conn.prepareStatement
            ("DELETE FROM veiculo WHERE id = ?");
            stmt.setInt(1, id);
            verif = stmt.executeUpdate();
        }
        catch(SQLException ex) {
            ex.printStackTrace();
        }
        return verif;
    }
    
    public List<Veiculo> listarTodos(){      //listar todos
        List<Veiculo> lstveiculo = new ArrayList<>();
    try{
        PreparedStatement ppStmt = conn.prepareStatement
        ("SELECT * FROM veiculo");
        ResultSet rs = ppStmt.executeQuery();        
        while(rs.next()){
            lstveiculo.add(getVeiculo(rs));
        }
    }
    catch(SQLException ex) {
        ex.printStackTrace();
    }
    return lstveiculo;
    }
    
    public Veiculo listarPorID(int id){      //listar por ID
        Veiculo veiculo = null;
        try{
            PreparedStatement ppStmt = conn.prepareStatement
            ("SELECT * FROM veiculo WHERE id = ?",
            ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ppStmt.setInt(1, id);
            ResultSet rs = ppStmt.executeQuery();
            rs.first();
            veiculo = getVeiculo(rs);
        }
        catch(SQLException ex){
            ex.printStackTrace();
        }
        return veiculo;
    }
    
        private Veiculo getVeiculo(ResultSet rs) throws SQLException {
        Veiculo veiculo = new Veiculo();
        veiculo.setId(rs.getInt("id"));
        veiculo.setNome(rs.getString("nome"));
        veiculo.setModelo(rs.getString("modelo"));
        veiculo.setMarca(rs.getString("marca"));
        veiculo.setAno(rs.getInt("ano"));
        veiculo.setPlaca(rs.getString("placa"));
        return veiculo;
    }
 
}
