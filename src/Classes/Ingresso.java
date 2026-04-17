package Classes;

/**
 *
 * @author Alaryce/Davy/Pedro Antonio
 */

public class Ingresso {
    private Sessao sessao;
    private Pessoa usuario;
    private float preco;
    private int id;

    public Ingresso(Sessao sessao, Pessoa usuario, float preco) {
        this.sessao = sessao;
        this.usuario = usuario;
        this.preco = preco;
    }
    
    public Ingresso(){
        
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Sessao getSessao() {
        return sessao;
    }

    public void setSessao(Sessao sessao) {
        this.sessao = sessao;
    }

    public Pessoa getUsuario() {
        return usuario;
    }

    public void setUsuario(Pessoa usuario) {
        this.usuario = usuario;
    }

    public float getPreco() {
        return preco;
    }

    public void setPreco(float preco) {
        this.preco = preco;
    }

    
}
