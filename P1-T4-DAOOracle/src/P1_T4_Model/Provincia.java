package P1_T4_Model;


/**
 * @author Adam
 * @version 1.0
 * @created 23-oct.-2025 16:24:33
 */
public class Provincia {

    private int codi;
    private String nom;

    public Provincia() {}

    public Provincia(int codi, String nom) {
        this.codi = codi;
        this.nom = nom;
    }
    
    
    public int getcodi() {
        return codi;
    }

    public void setcodi(int codi) {
        this.codi = codi;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    @Override
    public String toString() {
        return "Provincia{" + "codi=" + codi + ", nom='" + nom + '\'' + '}';
    }
}//end Provincia