/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electrisidad.ct.cursin90;

import java.util.List;

/**
 *
 * @author cr430
 */
public class central {
 

    public static double calculateCenterX(List<Residence> residences) {
        double weightedSumX = 0;
        int totalPopulation = 0;

        for (Residence res : residences) {
            weightedSumX += res.getCenterX() * res.getPopulation();
            totalPopulation += res.getPopulation();
        }

        return totalPopulation > 0 ? weightedSumX / totalPopulation : 0;
    }

    public static double calculateCenterY(List<Residence> residences) {
        double weightedSumY = 0;
        int totalPopulation = 0;

        for (Residence res : residences) {
            weightedSumY += res.getCenterY() * res.getPopulation();
            totalPopulation += res.getPopulation();
        }

        return totalPopulation > 0 ? weightedSumY / totalPopulation : 0;
    }
}  
}
