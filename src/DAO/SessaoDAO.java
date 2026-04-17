package DAO;
import Classes.*;
import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author Alaryce/Davy/Pedro Antonio
 */
public class SessaoDAO {
    
    Connection conexao;
    
    public SessaoDAO(){
        conexao = new Conexao().getConexao();
    }
    
    public boolean inserir(Sessao s){
        try {
            String sql = "insert into Sessao (id_filme, id_sala, hora, dataS) values (?, ?, ?, ?)";
            PreparedStatement ps = conexao.prepareStatement(sql);
            
            ps.setInt(1, s.getFilme().getCodigo());
            ps.setInt(2, s.getSala().getNumero());
            ps.setString(3, s.getHora());
            ps.setString(4, s.getData());
            
            ps.executeUpdate();
            return true;
            
        } catch (Exception e) {
            System.out.println("Erro ao inserir sessão: " + e);
            return false;
        }
    }
    
    public ArrayList<String> listarDatasDisponiveis() {
        ArrayList<String> listaDatas = new ArrayList<>();
        try {
            String sql = "select distinct dataS from Sessao order by dataS";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                listaDatas.add(rs.getString("dataS"));
            }
        } catch (Exception e) {
            System.out.println("Erro ao listar datas: " + e);
        }
        return listaDatas;
    }
    
    public ArrayList<Filme> buscarFilmesPorData(String data) {
        ArrayList<Filme> filmes = new ArrayList<>();
        try {
            String sql = "select distinct f.* from Filmes f " +
                         "inner join Sessao s on f.codigo = s.id_filme " +
                         "where s.dataS = ?";

            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setString(1, data);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Filme f = new Filme();

                f.setCodigo(rs.getInt("codigo"));
                f.setTitulo(rs.getString("titulo"));
                f.setGenero(rs.getString("genero"));

                try {
                    f.setAno(Integer.parseInt(rs.getString("ano")));
                } catch (NumberFormatException e) {
                    f.setAno(0);
                }
                
                f.setCaminhoImagem(rs.getString("caminho")); 
                f.setDiretor(rs.getString("diretor"));
                f.setDuracao(rs.getInt("duracao"));
                f.setClasIndicativa(rs.getString("clasIndicativa"));
                f.setSinopse(rs.getString("sinopse"));

                filmes.add(f);
            }
        } catch (Exception e) {
            System.out.println("Erro ao buscar filmes por data: " + e);
        }
        return filmes;
    }
    
    public ArrayList<Sessao> listarTodas() {  
        ArrayList<Sessao> lista = new ArrayList<>();
        
        try {
            String sql = "select s.id_sessao, s.hora, s.dataS, " +
                         "f.codigo, f.titulo, " +
                         "sa.numeroSala " +
                         "FROM Sessao s " +
                         "inner join Filmes f ON s.id_filme = f.codigo " +
                         "inner join Sala sa ON s.id_sala = sa.numeroSala " +
                         "order by s.dataS, s.hora";

            PreparedStatement ps = conexao.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Sessao s = new Sessao();
                s.setId(rs.getInt("id_sessao"));
                s.setHora(rs.getString("hora"));
                s.setData(rs.getString("dataS"));
                
                Filme f = new Filme();
                f.setCodigo(rs.getInt("codigo"));
                f.setTitulo(rs.getString("titulo"));
                s.setFilme(f);
                
                Sala sala = new Sala();
                sala.setNumero(rs.getInt("numeroSala"));
                s.setSala(sala);

                lista.add(s);
            }
        } catch (Exception e) {
            System.out.println("Erro ao listar sessões: " + e);
        }
        return lista;
    }
    
    public ArrayList<Sessao> listarPorFilme(int idFilme) {
        ArrayList<Sessao> lista = new ArrayList<>();
        
        try {
            String sql = "select s.id_sessao, s.hora, s.dataS, " +
                         "f.id_filme, f.titulo, " +
                         "sa.numeroSala " +
                         "FROM Sessao s " +
                         "inner join Filmes f ON s.id_filme = f.id_filme " +
                         "inner join Sala sa ON s.id_sala = sa.id_sala " +
                         "where s.id_filme = ? " +
                         "order by s.dataS, s.hora";

            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setInt(1, idFilme);
            
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Sessao s = new Sessao();
                s.setId(rs.getInt("id_sessao"));
                s.setHora(rs.getString("hora"));
                s.setData(rs.getString("dataS"));
                
                Filme f = new Filme();
                f.setCodigo(rs.getInt("id_filme")); 
                f.setTitulo(rs.getString("titulo"));
                s.setFilme(f);
                
                Sala sala = new Sala();
                sala.setNumero(rs.getInt("numeroSala"));
                s.setSala(sala);

                lista.add(s);
            }
        } catch (Exception e) {
            System.out.println("Erro ao listar sessões por filme: " + e);
        }
        return lista;
    }
    
    public boolean atualizar(Sessao s) {
        try {
            String sql = "UPDATE Sessao SET id_filme=?, id_sala=?, hora=?, dataS=? WHERE id_sessao=?";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setInt(1, s.getFilme().getCodigo());
            ps.setInt(2, s.getSala().getNumero());
            ps.setString(3, s.getHora());
            ps.setString(4, s.getData());
            ps.setInt(5, s.getId());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Erro ao atualizar sessão: " + e);
            return false;
        }
    }

    public boolean remover(int idSessao) {
        try {
            String sql = "DELETE FROM Sessao WHERE id_sessao = ?";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setInt(1, idSessao);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Erro ao remover sessão: " + e);
            return false;
        }
    }
    
    public ArrayList<Sessao> listarTodasCompleto() {
        ArrayList<Sessao> lista = new ArrayList<>();
        try {
            String sql = "SELECT s.id_sessao, s.hora, s.dataS, " +
                         "f.id_filme, f.titulo, f.genero, f.caminho, " + 
                         "sa.id_sala, sa.numeroSala " +
                         "FROM Sessao s " +
                         "INNER JOIN Filmes f ON s.id_filme = f.id_filme " + 
                         "INNER JOIN Sala sa ON s.id_sala = sa.id_sala " + 
                         "ORDER BY s.dataS, s.hora";

            PreparedStatement ps = conexao.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Sessao s = new Sessao();
                s.setId(rs.getInt("id_sessao"));
                s.setHora(rs.getString("hora"));
                s.setData(rs.getString("dataS"));

                Filme f = new Filme();
                f.setCodigo(rs.getInt("id_filme"));
                f.setTitulo(rs.getString("titulo"));
                f.setGenero(rs.getString("genero"));
                f.setCaminhoImagem(rs.getString("caminho"));
                s.setFilme(f);

                Sala sala = new Sala();
                sala.setNumero(rs.getInt("numeroSala")); 
                
                s.setSala(sala);

                lista.add(s);
            }
        } catch (Exception e) {
            System.out.println("Erro ao listar sessões: " + e);
        }
        return lista;
    }
    
    public ArrayList<Sessao> listarFilme(int codigoFilme) {
        ArrayList<Sessao> lista = new ArrayList<>();
        try {
            String sql = "SELECT * FROM Sessao WHERE id_filme = ?";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setInt(1, codigoFilme);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Sessao s = new Sessao();
                s.setId(rs.getInt("id_sessao"));
                
                lista.add(s);
            }
        } catch (Exception e) {
            System.out.println("Erro ao verificar sessões do filme: " + e);
        }
        return lista;
    }
}