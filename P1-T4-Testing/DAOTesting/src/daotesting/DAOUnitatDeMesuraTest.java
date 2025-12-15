/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daotesting;

import P1_T4_DAO.DAOUnitatDeMesura;
import P1_T4_Model.UnitatDeMesura;
import java.util.List;

/**
 *
 * @author Adam
 */
public class DAOUnitatDeMesuraTest {

    void testSelect() {

        DAOUnitatDeMesura dao = new DAOUnitatDeMesura();
        List<UnitatDeMesura> llista =  dao.getAll();
        
        System.out.println(">"+llista);

    }
    
}
