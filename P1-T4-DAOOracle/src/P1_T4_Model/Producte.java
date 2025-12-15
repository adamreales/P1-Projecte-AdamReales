package P1_T4_Model;


/**
 * @author Adam
 * @version 1.0
 * @created 23-oct.-2025 16:24:33
 */
public class Producte extends Item {

     public Producte() {}

    public int getCodiProducte() {
        return this.getcodiItem();
    }

    public void setCodiProducte(int codiProducte) {
        this.setcodiItem(codiProducte);
    }

    // ---- MÉTODOS PUENTE PARA QUE EL SERVLET FUNCIONE ----
    @Override public String getNom() { return super.getNom(); }
    @Override public void setNom(String nom) { super.setNom(nom); }

    public void setDescripcio(String desc) {
        super.setDescripcio(desc);
    }

    public String getDescripcio() {
        return super.getDescripcio();
    }

    public void setStock(int stock) {
        super.setStock(stock);
    }

    public int getStock() {
        return super.getStock();
    }
    
    
    
}

//end Producte