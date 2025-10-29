package co.edu.sena.primera_clase;

public class Main {
    public static void main(String [] args){
        Property p1 = new Property("Calle  #17-20","Apartamento en obra gris",150000000);
        Property p2 = new Property("Calle 53", "Casa",1250000000);
        Property p3 = new Property("Cr 13 No. 28-01","Casa", 260000000);


        p1.showInfo();
        p2.showInfo();
        p3.showInfo();
    }
}
