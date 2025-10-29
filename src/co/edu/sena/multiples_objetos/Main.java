package co.edu.sena.multiples_objetos;

public class Main {
    public static void main(String[] args) {
        Property p1 = new Property("Calle  #17-20", "Apartamento en obra gris", 150000000, "Constructora Bolivar");
        Property p2 = new Property("Calle 53", "Casa", 1250000000, "Fincaraiz");
        Property p3 = new Property("Cr 13 No. 28-01", "Casa", 260000000, "Ciencuadras");
        Property p4 = new Property("Edificio Cavipetrol", "Oficina", 880000000, "Metrocuadrado");
        Property p5 = new Property("San Patricio", "Apartamento", 489000000, "Ciencuadras");

        p1.showInfo();
        p2.showInfo();
        p3.showInfo();
        p4.showInfo();
        p5.showInfo();
    }
}    