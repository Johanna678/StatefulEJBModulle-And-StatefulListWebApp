/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB30/SessionLocal.java to edit this template
 */
package za.ac.tut.model.bl;

import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author johan
 */
@Local
public interface StatefulSBLocal {

    void add(int num);

    Integer getSize();

    List<Integer>getList();
    
}
