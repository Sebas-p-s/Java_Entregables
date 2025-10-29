package co.edu.sena.primera_clase;

public class Property {
    String address;
    String type;
    double price;

    public Property(String address, String type, double price) {
        this.address = address;
        this.type = type;
        this.price = price;
    }

    public void showInfo() {
        System.out.println("Dirección: " + address);
        System.out.println("Tipo: " + type);
        System.out.println("Precio: $" + String.format("%.0f", price));
        System.out.println();
    }
}
