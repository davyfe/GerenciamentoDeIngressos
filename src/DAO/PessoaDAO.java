package DAO;

import Classes.*;
import java.sql.*;
        
/**
 *
 * @author Alaryce/Davy/Pedro Antonio
 */
public class PessoaDAO {
    Connection conexao;

    public PessoaDAO(){
        conexao = new Conexao().getConexao();        
    }    
    
    public void inserir(Pessoa p){
        try{
            String sql = "insert into Pessoa (nome, cpf, email, senha, telefone, dataNasc, tipo) values (?, ?, ?, ?, ?, ?, ?)";
            
            PreparedStatement ps = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            
            ps.setString(1, p.getNome());
            ps.setString(2, p.getCpf());
            ps.setString(3, p.getEmail());
            ps.setString(4, p.getSenha());
            ps.setString(5, p.getTelefone());
            ps.setString(6, p.getDataNasc());
            ps.setString(7, p.getTipo());
            
            ps.executeUpdate();
            
            ResultSet rs = ps.getGeneratedKeys();
            if(rs.next()){
                int idGerado = rs.getInt(1);
                p.setId(idGerado);
                System.out.println("Pessoa cadastrada com ID: " + idGerado);
            }
            
        } catch(Exception e){
            System.out.println("Erro ao inserir pessoa: " + e);
        }
    }
    
    public void remover(int id){
        try{
            String sql = "delete from Pessoa where id = ?";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch(Exception e){
            System.out.println("Erro ao remover: " + e);
        }
    }
    
    public void atualizar(Pessoa p) {
        try {
            String sql = "UPDATE Pessoa SET nome=?, cpf=?, email=?, senha=?, telefone=?, dataNasc=?, tipo=? WHERE id=?";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setString(1, p.getNome());
            ps.setString(2, p.getCpf());
            ps.setString(3, p.getEmail());
            ps.setString(4, p.getSenha());
            ps.setString(5, p.getTelefone());
            ps.setString(6, p.getDataNasc());
            ps.setString(7, p.getTipo());
            ps.setInt(8, p.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Erro ao atualizar pessoa: " + e);
        }
    }
    
    public Pessoa login(String email, String senha) {
        try {
            String sqlEmail = "select * from Pessoa where email = ?";
            PreparedStatement ps1 = conexao.prepareStatement(sqlEmail);
            ps1.setString(1, email);
            ResultSet rs1 = ps1.executeQuery();

            if (!rs1.next()) {
                return new Pessoa("EMAIL_NAO_EXISTE", "", "", "", "", "", "");
            }

            String senhaCorreta = rs1.getString("senha");
            if (!senhaCorreta.equals(senha)) {
                return new Pessoa("SENHA_INCORRETA", "", "", "", "", "", "");
            }

            Pessoa p = new Pessoa();
            p.setId(rs1.getInt("id"));
            p.setNome(rs1.getString("nome"));
            p.setCpf(rs1.getString("cpf"));
            p.setEmail(rs1.getString("email"));
            p.setSenha(rs1.getString("senha"));
            p.setTelefone(rs1.getString("telefone"));
            p.setDataNasc(rs1.getString("dataNasc"));
            p.setTipo(rs1.getString("tipo"));
            
            return p;

        } catch (Exception e) {
            System.out.println("Erro no login: " + e);
        }
        return null;
    }
    
}
