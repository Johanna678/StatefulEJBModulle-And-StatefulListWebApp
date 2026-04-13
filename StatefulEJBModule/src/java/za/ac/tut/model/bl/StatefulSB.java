/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB30/StatefulEjbClass.java to edit this template
 */
package za.ac.tut.model.bl;

import java.util.ArrayList;
import java.util.List;
import javax.ejb.Stateful;

/**
 *
 * @author johan
 */
@Stateful
public class StatefulSB implements StatefulSBLocal {

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
    private List<Integer>numbers=new ArrayList<>();

    @Override
    public void add(int num) {
        numbers.add(num);
    }

    @Override
    public Integer getSize() {
        return numbers.size();
    }

    @Override
    public List<Integer> getList() {
        return null;
    }
    
}
