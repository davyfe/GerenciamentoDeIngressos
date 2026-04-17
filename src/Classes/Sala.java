package Classes;

/**
 *
 * @author Alaryce/Davy/Pedro Antonio
 */
public class Sala {
    
    private int numero;
    private boolean status;

    public Sala(int numero, boolean status) {
        this.numero = numero;
        this.status = status;
    }
    
    public Sala(){
        
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public boolean getStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
    
}
