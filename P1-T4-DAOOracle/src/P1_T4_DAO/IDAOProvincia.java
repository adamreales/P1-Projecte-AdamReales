package P1_T4_DAO;

import P1_T4_Model.Provincia;
import java.util.List;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Adam
 */
public interface IDAOProvincia
{
    void delete(int codi);
    List<Provincia> getAll();
    void insert(Provincia provincia);
    void update(Provincia provincia);
    Provincia getById(int codi);
     
    
}
