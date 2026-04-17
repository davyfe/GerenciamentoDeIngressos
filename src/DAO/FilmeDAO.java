package DAO;
import Classes.Filme;
import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author Alaryce/Davy/Pedro Antonio
 */
public class FilmeDAO {

    Connection conexao;

    public FilmeDAO() {
        conexao = new Conexao().getConexao();
    }

    public boolean inserir(Filme f) {
        try {
            String sql = "insert into Filmes(codigo, titulo, genero, sinopse, diretor, ano, clasIndicativa, duracao, caminho) "
                    + "values (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conexao.prepareStatement(sql);

            ps.setInt(1, f.getCodigo());
            ps.setString(2, f.getTitulo());
            ps.setString(3, f.getGenero());
            ps.setString(4, f.getSinopse());
            ps.setString(5, f.getDiretor());
            ps.setInt(6, f.getAno());
            ps.setString(7, f.getClasIndicativa());
            ps.setInt(8, f.getDuracao());
            ps.setString(9, f.getCaminhoImagem());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Erro no banco: " + e);
            return false;
        }
    }

    public ArrayList<Filme> listarTodos() {
        ArrayList<Filme> lista = new ArrayList<>();

        try {
            String sql = "select * from Filmes";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Filme f = new Filme(
                    rs.getInt("codigo"),
                    rs.getString("titulo"),
                    rs.getString("genero"),
                    rs.getString("sinopse"),
                    rs.getString("diretor"),
                    rs.getInt("ano"),
                    rs.getString("clasIndicativa"),
                    rs.getInt("duracao"),
                    rs.getString("caminho")
                );

                lista.add(f);
            }

        } catch (Exception e) {
            System.out.println("Erro ao listar: " + e);
        }

        return lista;
    }
    
    public Filme buscarPorTitulo(String tituloBusca) {
        try {
            String sql = "select * from Filmes where titulo like ?";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setString(1, "%" + tituloBusca + "%");

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Filme f = new Filme(
                    rs.getInt("codigo"),
                    rs.getString("titulo"),
                    rs.getString("genero"),
                    rs.getString("sinopse"),
                    rs.getString("diretor"),
                    rs.getInt("ano"),
                    rs.getString("clasIndicativa"),
                    rs.getInt("duracao"),
                    rs.getString("caminho")
                );
                return f;
            }

        } catch (Exception e) {
            System.out.println("Erro ao buscar filme: " + e);
        }
        return null;
    }
    
    public boolean atualizar(Filme f) {
        try {
            String sql = "update Filmes set titulo=?, genero=?, sinopse=?, diretor=?, ano=?, clasIndicativa=?, duracao=?, caminho=? where codigo=?";

            PreparedStatement ps = conexao.prepareStatement(sql);

            ps.setString(1, f.getTitulo());
            ps.setString(2, f.getGenero());
            ps.setString(3, f.getSinopse());
            ps.setString(4, f.getDiretor());
            ps.setInt(5, f.getAno());
            ps.setString(6, f.getClasIndicativa());
            ps.setInt(7, f.getDuracao());
            ps.setString(8, f.getCaminhoImagem());
            ps.setInt(9, f.getCodigo());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Erro ao atualizar filme: " + e);
            return false;
        }
    }
    
    public boolean excluir(int codigo) {
        try {
            String sql = "DELETE FROM Filmes WHERE codigo = ?";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setInt(1, codigo);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Erro ao excluir filme: " + e);
            return false;
        }
    }
}
