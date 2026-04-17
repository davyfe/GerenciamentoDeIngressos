package Classes;

/**
 *
 * @author Alaryce/Davy/Pedro Antonio
 */
public class Sessao {
    
    private Filme filme;
    private Sala sala;
    private String hora, data;
    private int id;

    public Sessao(Filme filme, Sala sala, String hora, String data) {
        this.filme = filme;
        this.sala = sala;
        this.hora = hora;
        this.data = data;
    }
    
    public Sessao(){
        
    }

    public Filme getFilme() {
        return filme;
    }

    public void setFilme(Filme filme) {
        this.filme = filme;
    }

    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
}
