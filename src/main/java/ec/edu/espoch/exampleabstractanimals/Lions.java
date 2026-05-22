/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.exampleabstractanimals;

/**
 *
 * @author RYZEN 7
 */
public class Lions extends Felines {
    
    @Override
    public  String getScientifiName(){
        return "Pantera Lions ";
    }
    
    @Override
    public String getSound(){
        return "Roaring";
        
    }
    
    @Override
    public  String getFood(){
        return "";
    }
    
    @Override
    public String getHabitat(){
        return "grassland";
    }
}
