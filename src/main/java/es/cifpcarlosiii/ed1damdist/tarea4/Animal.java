package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Clase padre de todas las demás clases con el atributo nombre que va a ser heredado por todas estas.
 * @autor Jose Ortega
 * @version 1.1
 */
public class Animal {

    public Animal() {

    }

    /**
     * Nos da el nombre del animal
     * @return {String} devuelve una cadena cogiendo el atributo "nombre"
     */
    @Override
    public String toString() {
        return "Animal{" +
                "nombre='" + getNombre() + '\'' +
                '}';
    }

    private String nombre;

    /**
     * Podemos llamarlo para tener una impresión en pantalla de lo que necesita comer
     */
    void comer() {
        System.out.println("Necesita comer diarimente para sobrevivir");
    }

    /**
     * podemos llamarlo para tener una descripción por pantalla de lo que necesita dormir
     */
    void dormir() {
        System.out.println("Dormir es indispensable para descansar");
    }

    /**
     * Podemos llamarlo para tener una descripción por pantalla de su reproducción
     */
    void reproducir() {
        System.out.println("Originar nuevos seres vivos");
    }

    /**
     * Le pasa un objeto tipo "Animal" e imprimer un texto con su mismo nombre
     * @param a {Animal}
     */
    void relacionar(Animal a) {
        System.out.println("Con el animal: " + a.getNombre());
    }

    /**
     * Metodo para coger el atributo nombre
     * @return {String} devuelve el nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Metodo set para el atributo "nombre"
     * @param nombre {String} para "setear" un nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**3
     * Constructor con parametro de esta clase
     * @param nombre {String} parametro con el atributo nombre
     */
    public Animal(String nombre) {
        this.nombre = nombre;
    }
}
