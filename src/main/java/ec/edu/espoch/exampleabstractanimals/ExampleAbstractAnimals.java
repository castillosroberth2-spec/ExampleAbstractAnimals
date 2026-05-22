package ec.edu.espoch.exampleabstractanimals;

public class ExampleAbstractAnimals {

    public static void main(String[] args) {
        Animals animal1= new Dogs();
        Animals animal2= new Wolves();
        Animals animal3  = new Lions();
        Animals animal4 = new Cats();
        
        Animals[] animals = new Animals[4];
        
        animals[0] = animal1;
        animals[1] = animal2;
        animals[2] = animal3; 
        animals[3] = animal4;
        
        for (int i = 0 ; i< animals.length;i++){
        System.out.println("Sound: " + animals[i].getSound());
        System.out.println("Scientific Name: " + animals[i].getScientifiName());
        System.out.println("Food: " + animals[i].getFood());
        System.out.println("Habitat: " + animals[i].getHabitat());
        }
        
    }
}
