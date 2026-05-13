package es.cifpcarlosiii.ed1damdist.tarea4;

public class Gato extends Mamifero {

    private int pelos;

    /**
     * Constructor por defecto de la clase
     */
    public Gato() {

    }

    /**
     * Imprime por pantalla el tipo de sueño de este animal
     */
    @Override
    void dormir() {
        System.out.println("El gato se pasa todo el día durmiendo");
    }

    /**
     * Imprime por pantalla el tipo de sonido de este animal
     */
    void maullar() {
        System.out.println("Es lo que hacen los gatos");
    }

    /**
     * Relaciona este animal con su clase pàdre "Animal" imprimiendo por pantalla un texto con el nombre
     * @param p {Animal}
     */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el gato: " + p.getNombre());
    }

    /**
     * Nos da el numero de pelos que tiene el gato
     * @return {int} numero de "pelos"
     */
    public int getPelos() {
        return pelos;
    }

    /**
     * Para "setear" un numero de pelos
     * @param pelos {int} numero de "pelos"
     */
    public void setPelos(int pelos) {
        this.pelos = pelos;
    }

    /**
     * Constructor con parametros
     * @param nombre {Animal} atributo que nos da la clase padre
     */
    public Gato(String nombre) {
        super(nombre);
    }
}
