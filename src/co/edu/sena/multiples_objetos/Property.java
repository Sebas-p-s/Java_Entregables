package co.edu.sena.multiples_objetos;

public class Property {
    String address;
    String type;
    double price;
    String inmobiliaria;

    public Property(String address, String type, double price,String inmobiliaria) {
        this.address = address;
        this.type = type;
        this.price = price;
        this.inmobiliaria = inmobiliaria;
    }

    public void showInfo() {
        System.out.println("Dirección: " + address);
        System.out.println("Tipo: " + type);
        // Aqui ese String.format es porque en terminal sale como un numero elevado de respuesta
        System.out.println("Precio: $" + String.format("%.0f", price));
        System.out.println("Inmobiliaria: " + inmobiliaria);

        System.out.println();
    }
}