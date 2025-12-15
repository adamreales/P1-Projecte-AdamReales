package P1_T4_Model;
/**
 * @author Adam
 * @version 1.0
 * @created 23-oct.-2025 16:24:33
 */
public class Item {
    public int codiItem;
    public String descripcio;
    public boolean esProducte;
    public byte[] foto; 
    public String nom;
    public int stock;

    public Item() {
    }

    public int getcodiItem() {
        return codiItem;
    }

    public String getDescripcio() {
        return descripcio;
    }

    
    public String getNom() {
        return nom;
    }

    public int getStock() {
        return stock;
    }

    public boolean isesProducte() {
        return esProducte;
    }

    public void setcodiItem(int newVal) {
        codiItem = newVal;
    }

    public void setDescripcio(String newVal) {
        descripcio = newVal;
    }

    public void setesProducte(boolean newVal) {
        esProducte = newVal;
    }
  
    public byte[] getFoto() {
        return foto;
    }

    public void setFoto(byte[] foto) {
        this.foto = foto;
    }
    public void setNom(String newVal) {
        nom = newVal;
    }

    public void setStock(int newVal) {
        stock = newVal;
    }

    @Override
    public String toString() {
        return "Item{" +
            "codiItem=" + codiItem +
            ", nom='" + nom + '\'' +
            ", descripcio='" + descripcio + '\'' +
            ", stock=" + stock +
            ", esProducte=" + esProducte +
            '}';
    }
}//end Item