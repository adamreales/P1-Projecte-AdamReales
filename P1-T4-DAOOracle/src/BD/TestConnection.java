package BD;

import P1_T4_DAO.DAOComponent;
import P1_T4_DAO.DAOCompres;
import P1_T4_DAO.DAOItem;
import P1_T4_DAO.DAOMunicipi;
import P1_T4_DAO.DAOProducte;
import P1_T4_DAO.DAOProveidor;
import P1_T4_DAO.DAOProvincia;
import P1_T4_DAO.DAOUnitatDeMesura;
import P1_T4_Model.Component;
import P1_T4_Model.Compres;
import P1_T4_Model.Item;
import P1_T4_Model.Municipi;
import P1_T4_Model.Producte;
import P1_T4_Model.Provincia;
import P1_T4_Model.UnitatDeMesura;
import java.util.List;
import model.Model.Proveidor;

public class TestConnection {
    public static void main(String[] args) {
        try {
            DAOUnitatDeMesura daoUM = new DAOUnitatDeMesura();
            List<UnitatDeMesura> unidades = daoUM.getAll();

            DAOProvincia daoP = new DAOProvincia();
            List<Provincia> provincias = daoP.getAll();
            

            System.out.println("------ UNITATS DE MESURA ------");
            for (UnitatDeMesura u : unidades) {
                System.out.println(u);
            }

            System.out.println("------ Provincia ------");
            for (Provincia p : provincias) {
                System.out.println(p);
            }
            
            DAOMunicipi daoM = new DAOMunicipi();
            List<Municipi> municipis = daoM.getAll();
            
            System.out.println("------ Municipi ------");
            for (Municipi m : municipis) {
                System.out.println(m);
            }
            
            DAOItem daoI = new DAOItem();
            List<Item> items = daoI.getAll();
            
            System.out.println("------ Item ------");
            for (Item i : items) {
                System.out.println(i);
            }
            
            DAOProducte daoPro = new DAOProducte();
            List<Producte> productos = daoPro.getAll();
            
            System.out.println("------ Producte ------");
            for (Producte p : productos) {
                System.out.println(p);
            }
            
            DAOComponent daoC = new DAOComponent();
            List<Component> components = daoC.getAll();
            
            System.out.println("------ Components ------");
            for (Component c : components) {
                System.out.println(c);
            }
            
            DAOProveidor dao = new DAOProveidor();
            List<Proveidor> proveidors = dao.getAll();

            System.out.println("------ PROVEIDORS ------");
            for (Proveidor p : proveidors) {
                System.out.println(p.getcodiProveidor() + " - " + p.getraoSocial() + " (" + p.getcif() + ")");
            }
            DAOCompres daoCom = new DAOCompres();
            List<Compres> compres = daoCom.getAll();
            
            System.out.println("------ Compres ------");
            for (Compres co : compres) {
                System.out.println(co);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
