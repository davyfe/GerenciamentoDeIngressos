package DAO;

import java.sql.*;

/**
 *
 * @author Cledja/Alaryce/Davy/Pedro Antonio
 */
public class Conexao {
    static Connection connection = null;
    String user = "root";
    String password = ""; // <--- INSIRA SUA SENHA LOCAL AQUI
    String database = "projeto";
    String url = "jdbc:mysql://localhost:3306/"+database;

    public Conexao() {
        try {
            connection = DriverManager.getConnection(url, user, password);
            System.out.println("Conexao realizada com sucesso");
        } catch (SQLException e) {
            System.out.println("Problema na conexao: " + e.getMessage());
        }
    }

    public static Connection getConexao() {
        return connection;
    }
}