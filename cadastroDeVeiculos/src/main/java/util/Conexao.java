package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Conexao {
    
    final private String driver="com.mysql.cj.jdbc.Driver"; //ponte que liga o projeto com o banco de dados
    final private String url="jdbc:mysql://localhost:3306/veiculo"; //caminho do banco de dados
    final private String usuario = "root";
    final private String senha = "2000Junin";
    
    public Connection conectar(){ //método publico conectar que retorna uma connection
    
        Connection conn = null;
        try{
            Class.forName(driver);
            conn = DriverManager.getConnection(url, usuario, senha);
        }
        catch(ClassNotFoundException ex){ //excecao se o driver nao for encontrado
            ex.printStackTrace();
        }
        catch(SQLException ex){   //excecao se o driver encontrado porem usuario e senha estiverem incorretos
            ex.printStackTrace();
        }
        return conn;
    }
}