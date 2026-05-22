package ec.edu.espoch.exampleabstractanimals;

public class Dogs extends Canids {
    
    @Override
    public  String getScientifiName(){
        return " Canis lupus familiaris";
    }
    
    @Override
    public String getSound(){
        return "Barking";
        
    }
    
    @Override
    public  String getFood(){
        return "Nice";
    }
    
    @Override
    public String getHabitat(){
        return "Dometics";
        
    }
    
    
}
