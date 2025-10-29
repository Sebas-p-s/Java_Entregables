<h1>Comparación De Paradigmas</h1>

## Programacion Estructurada

> Este tipo de programación consiste en programar como si fuera una lista paso a paso, se usa en programas sencillos que no requieran una escalabilidad más adelante.

> Tambien es una programacón que no es facil de relacionar porque utiliza funciones que muchas son sueltas asi que se pueden llamar en cualquier linea de codigo.

 ```java
public class src.co.edu.sena.multiples_objetos.src.co.edu.sena.primera_clase_simple.Main { 
	public static void main(String[] args) { 
    // programar una suma
    int x = 2 ;
    int y = 3;
    int suma = x + y;

    System.out.println(suma);

    }
}
 ```

## Programacion Orientada a Objetos

> Este tipo de programacion consiste más en que tu analices lo que quieras programar como objetos con caracteristicas y acciones, también se le dice abstraccion. Entonces se pasan estos objetos a programacion, lo cual facilita la programacio.

> Este metodo es muy interesante porque es más dificil que la programacion estructurada pero es mucho mejor a la hora de la escalabilidad porque todo esta ordenado ademas que no se programa como si fuera un paso a paso sino como una plantilla que se puede llamar cada vez que queramos usar para crear un objeto nuevo de una categoria que hayamos creado.

> En palabras faciles deberiamos imaginarnos una casa, sabemos que tiene: Ventanas, puertas, habitaciones, baños y cocina. Esta casa se puede cerrar puertas, abrir puertas, abrir ventanas y cerrar ventanas. Con esto podemos instanciar y crear varias casas con esas caracteristicas a nuestro gusto y que hagan esas acciones.

 ```java
 public class Suma{
    //Programar una suma con POO
    int x;
    int y;
    public void suma(){
        System.out.println("Suma: " + (x + y));
    }

    public static void main(String[] args){
        Suma s = new Suma();
        s.x = 2;
        s.y = 3;

        s.suma();
    }
 }

  ```


