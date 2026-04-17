package DAO;
import Classes.*;
import java.sql.*;
       
/**
 *
 * @author Alaryce/Davy/Pedro Antonio
 */
public class IngressoDAO {
    Connection conexao;

    public IngressoDAO(){
        conexao = new Conexao().getConexao();        
    }    
    public boolean inserir(Ingresso i){
        try{
            String sql = "insert into Ingresso (id_sessao, id, preco) values (?, ?, ?)";
            PreparedStatement ps = conexao.prepareStatement(sql);

            ps.setInt(1, i.getSessao().getId());
            ps.setInt(2, i.getUsuario().getId());
            ps.setFloat(3, i.getPreco());


            ps.executeUpdate();
            return true;

        } catch(Exception e){
            System.out.println("Erro ao vender ingresso: " + e);
            return false;
        }
    }
    
    public boolean atualizar(Ingresso i) {
        try {
            String sql = "UPDATE Ingresso SET id_sessao=?, id=?, preco=? WHERE id_ingresso=?"; 
            
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setInt(1, i.getSessao().getId());
            ps.setInt(2, i.getUsuario().getId());
            ps.setFloat(3, i.getPreco());
            
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Erro ao atualizar ingresso: " + e);
            return false;
        }
    }

    public boolean remover(int idIngresso) {
        try {
            String sql = "DELETE FROM Ingresso WHERE id_ingresso = ?";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setInt(1, idIngresso);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Erro ao remover ingresso: " + e);
            return false;
        }
    }
    
    public java.util.ArrayList<Ingresso> listarTodosCompleto() {
        java.util.ArrayList<Ingresso> lista = new java.util.ArrayList<>();

        try {
            String sql = "SELECT i.id_ingresso, i.preco, " +
                         "p.id, p.nome, p.cpf, " +
                         "s.id_sessao, s.dataS, s.hora, " +
                         "f.id_filme, f.titulo, f.genero, " +
                         "sa.numeroSala " +
                         "FROM Ingresso i " +
                         "INNER JOIN Pessoa p ON i.id = p.id " +
                         "INNER JOIN Sessao s ON i.id_sessao = s.id_sessao " +
                         "INNER JOIN Filmes f ON s.id_filme = f.id_filme " +
                         "INNER JOIN Sala sa ON s.id_sala = sa.id_sala";

            PreparedStatement ps = conexao.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Ingresso i = new Ingresso();
                i.setId(rs.getInt("id_ingresso"));
                i.setPreco(rs.getFloat("preco"));

                Pessoa p = new Pessoa();
                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setCpf(rs.getString("cpf"));
                i.setUsuario(p);

                Sessao s = new Sessao();
                s.setId(rs.getInt("id_sessao"));
                s.setData(rs.getString("dataS"));
                s.setHora(rs.getString("hora"));

                Filme f = new Filme();
                f.setTitulo(rs.getString("titulo"));
                f.setGenero(rs.getString("genero"));
                s.setFilme(f);

                Sala sala = new Sala();
                sala.setNumero(rs.getInt("numeroSala"));
                s.setSala(sala);

                i.setSessao(s);

                lista.add(i);
            }
        } catch (Exception e) {
            System.out.println("Erro ao listar ingressos: " + e);
        }
        return lista;
    }
    
    public java.util.ArrayList<Ingresso> listarPorUsuario(int idUsuario) {
        java.util.ArrayList<Ingresso> lista = new java.util.ArrayList<>();

        try {
            String sql = "SELECT i.id_ingresso, i.preco, " +
                         "s.id_sessao, s.dataS, s.hora, " +
                         "f.titulo, " +
                         "sa.numeroSala " +
                         "FROM Ingresso i " +
                         "INNER JOIN Sessao s ON i.id_sessao = s.id_sessao " +
                         "INNER JOIN Filmes f ON s.id_filme = f.codigo " + 
                         "INNER JOIN Sala sa ON s.id_sala = sa.numeroSala " + 
                         "WHERE i.id = ?"; 

            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setInt(1, idUsuario);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Ingresso i = new Ingresso();
                i.setId(rs.getInt("id_ingresso"));
                i.setPreco(rs.getFloat("preco"));

                Sessao s = new Sessao();
                s.setData(rs.getString("dataS"));
                s.setHora(rs.getString("hora"));

                Filme f = new Filme();
                f.setTitulo(rs.getString("titulo"));
                s.setFilme(f);

                Sala sala = new Sala();
                sala.setNumero(rs.getInt("numeroSala"));
                s.setSala(sala);

                i.setSessao(s);

                lista.add(i);
            }
        } catch (Exception e) {
            System.out.println("Erro ao listar compras do usuário: " + e);
        }
        return lista;
    }
}
