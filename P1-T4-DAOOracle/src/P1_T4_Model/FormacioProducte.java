package P1_T4_Model;


/**
 * @author Adam
 * @version 1.0
 * @created 23-oct.-2025 16:24:33
 */
public class FormacioProducte {

private int codiProducte;
    private int codiItem;
    private double quantitat;

    private Item item;          // datos del ITEM
    private Component component; // opcional si quieres info extra del componente

    // ----- CONSTRUCTOR -----
    public FormacioProducte() {}

    // ----- GETTERS -----
    public int getCodiProducte() {
        return codiProducte;
    }

    public int getCodiItem() {
        return codiItem;
    }

    public double getQuantitat() {
        return quantitat;
    }

    public Item getItem() {
        return item;
    }

    public Component getComponent() {
        return component;
    }

    // ----- SETTERS -----
    public void setCodiProducte(int codiProducte) {
        this.codiProducte = codiProducte;
    }

    public void setCodiItem(int codiItem) {
        this.codiItem = codiItem;
    }

    public void setQuantitat(double quantitat) {
        this.quantitat = quantitat;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public void setComponent(Component component) {
        this.component = component;
    }
}