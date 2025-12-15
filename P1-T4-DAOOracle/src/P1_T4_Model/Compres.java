package P1_T4_Model;

/**
 * @author Adam
 * @version 1.0
 * @created 23-oct.-2025 16:24:33
 */
public class Compres {
    private int codiComponent;
    private int codiProveidor;
    private double preu;

    public Compres() {
    }

    public int getcodiComponent() {
        return codiComponent;
    }

    public int getcodiProveidor() {
        return codiProveidor;
    }

    public double getpreu() {
        return preu;
    }

    public void setcodiComponent(int newVal) {
        codiComponent = newVal;
    }

    public void setcodiProveidor(int newVal) {
        codiProveidor = newVal;
    }

    public void setpreu(double newVal) {
        preu = newVal;
    }

    @Override
    public String toString() {
        return "Compres{" + "codiComponent=" + codiComponent + ", codiProveidor=" + codiProveidor + ", preu=" + preu + '}';
    }
    
}//end Compres