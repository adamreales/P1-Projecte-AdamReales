package P1_T4_Model;


/**
 * @author Adam
 * @version 1.0
 * @created 23-oct.-2025 16:24:33
 */

public class Component extends Item {

    private int codiComponent;
    private int codiFabricant;
    private double preuMig;
    private int codiMesura;

    public Component() {}

    public int getcodiComponent() {
        return this.getcodiItem();
    }

    public void setcodiComponent(int codiComponent) {
        this.setcodiItem(codiComponent);
    }

    public int getcodiFabricant() {
        return codiFabricant;
    }

    public void setcodiFabricant(int codiFabricant) {
        this.codiFabricant = codiFabricant;
    }

    public double getpreuMig() {
        return preuMig;
    }

    public void setpreuMig(double preuMig) {
        this.preuMig = preuMig;
    }

    public int getcodiMesura() {
        return codiMesura;
    }

    public void setcodiMesura(int codiMesura) {
        this.codiMesura = codiMesura;
    }
}
//end Component