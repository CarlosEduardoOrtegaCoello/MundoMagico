public class Guerrero extends Personaje {

    protected String arma;
    protected int fuerza;

    public Guerrero(String nombre, int edad, String raza, int nivel, String arma, int fuerza) {
        super(nombre, edad, raza, nivel);
        this.arma = arma;
        this.fuerza = fuerza;
    }

    public void atacar() {
        System.out.println("El guerrero " + getNombre() + " ataca con su " + arma);
    }

    public void entrenarFuerza() {
        fuerza += 5;
    }

    public void mostrarFuerza() {
        System.out.println("Fuerza actual: " + fuerza);
    }
}
