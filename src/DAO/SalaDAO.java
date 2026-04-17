package DAO;
import Classes.*;
import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author Alaryce/Davy/Pedro Antonio
 */
public class SalaDAO {
    Connection conexao;

    public SalaDAO(){
        conexao = new Conexao().getConexao();        
    }
    
    public void inserir(Sala s){
        try{
            String sql = "insert into Sala (numeroSala, statusS) values (?, ?)";
            PreparedStatement ps = conexao.prepareStatement(sql);
            
            ps.setInt(1, s.getNumero());
            ps.setBoolean(2, s.getStatus());
            
            ps.executeUpdate();
            
        } catch(Exception e){
            System.out.println("Erro no banco: "+e);
        }
    }
    
    public void remover(int numero){
        try{
            String sql = "delete from Sala where numeroSala = ?";
            PreparedStatement ps = conexao.prepareStatement(sql);
            
            ps.setInt(1, numero);
          
            ps.executeUpdate();
            
        } catch(Exception e){
            System.out.println("Erro no banco: "+e);
        }
    }
    
    public ArrayList<Sala> listarTodos() {
        ArrayList<Sala> lista = new ArrayList<>();
        try {
            String sql = "select * from Sala";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Sala s = new Sala(
                    rs.getInt("numeroSala"),
                    rs.getBoolean("statusS")
                );
                lista.add(s);
            }
        } catch (Exception e) {
            System.out.println("Erro ao listar salas: " + e);
        }
        return lista;
    }
    
    public boolean atualizar(Sala s) {
        try {
            String sql = "UPDATE Sala SET statusS = ? WHERE numeroSala = ?";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setBoolean(1, s.getStatus());
            ps.setInt(2, s.getNumero());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Erro ao atualizar sala: " + e);
            return false;
        }
    }
}
