package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Última clase en la gerarquía de herencia junto a Gato, que hereda de Mamifero y Animal
 * @author Jose Ortega
 * @version 1.1
 */

public class Perro extends Mamifero {

    public Perro() {

    }

    /**+
     * imprime por pantalla un texto con el tipo de sueño de este animal
     */
    @Override
    void dormir() {
        System.out.println("El perro debe dormir en funcion del ejericio que realiza");
    }

    /**
     * imprimer por pantalla un texto con su acción de ladrar
     */
    void ladrar() {
        System.out.println("Es una labor social de guarda");
    }

    /**
     * imprime por pantalla como suena su gruñido
     */
    void gruñir() {
        System.out.println("Es un sonido ronco y sostenido");
    }

    /**
     * Metodo que relaciona este animal con la clase padre "Animal" imprimiendo el nombre
     * @param p {Animal}
     */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el perro: " + p.getNombre());
    }

    /**
     *
     * @return {String} devuelve el nombre de la clase Animal
     */
    String ToString() {
        return this.getNombre();
    }

    /**
     * Constructor con parametros
     * @param nombre {String} coge el atributo "nombre" de la clase padre
     */
    public Perro(String nombre) {
        super(nombre);
    }
}
