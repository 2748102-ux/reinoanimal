package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Segunda clase en el orden de herencia, en la que tenemos un tipo de animal
 * @author Jose Ortega
 * @version 1.1
 */

public class Mamifero extends Animal {
    /**
     * Constructor con parametro que nos coge los atributos de la clase padre
     * @param nombre {String} atributo nombre de la clase padre
     */
    public Mamifero(String nombre) {
        super(nombre);
    }

    /**
     * Constructor por defecto
     */
    public Mamifero() {

    }

    /**
     * podemos llamarlo para imprimir por pantalla el tipo de reproducción de esta clase
     *
     */
    @Override
    void reproducir() {
        System.out.println("La reproduccion es vivipara");
    }

    /**
     * Crea una relación entre la clase padre "Animal" y coge su atributo "nombre"
     * @param m {Animal}
     */
    @Override
    void relacionar(Animal m) {
        System.out.println("Con el mamifero: " + m.getNombre());
    }
}
