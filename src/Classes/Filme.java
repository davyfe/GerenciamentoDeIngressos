package Classes;

/**
 *
 * @author Alaryce/Davy/Pedro Antonio
 */

/**
 * 
 * Esta classe serve para manipular o objeto filme, que é cadastrado
 * no banco de dados, com seus respectivos atributos.
 */
public class Filme {
    
    private int codigo;
    private String titulo, genero, sinopse, diretor;
    private int ano;
    private String clasIndicativa;
    private int duracao; //em minutos
    private String caminhoImagem;

    // 
    public Filme() {
    }
    
    public Filme(int codigo, String titulo, String genero, String sinopse, String diretor, int ano, String clasIndicativa, int duracao, String caminhoImagem) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.genero = genero;
        this.sinopse = sinopse;
        this.diretor = diretor;
        this.ano = ano;
        this.clasIndicativa = clasIndicativa;
        this.duracao = duracao;
        this.caminhoImagem = caminhoImagem;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getSinopse() {
        return sinopse;
    }

    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getClasIndicativa() {
        return clasIndicativa;
    }

    public void setClasIndicativa(String clasIndicativa) {
        this.clasIndicativa = clasIndicativa;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public String getCaminhoImagem() {
        return caminhoImagem;
    }

    public void setCaminhoImagem(String caminhoImagem) {
        this.caminhoImagem = caminhoImagem;
    }

    
}
