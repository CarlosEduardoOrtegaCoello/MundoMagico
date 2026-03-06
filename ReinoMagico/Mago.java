public class Mago extends Personaje {

    protected String tipoMagia;
    protected int mana;

    public Mago(String nombre, int edad, String raza, int nivel, String tipoMagia, int mana) {
        super(nombre, edad, raza, nivel);
        this.tipoMagia = tipoMagia;
        this.mana = mana;
    }

    public void lanzarHechizo() {
        System.out.println("El mago " + getNombre() + " lanza un hechizo de tipo " + tipoMagia);
        mana -= 10;
    }

    public void mostrarMana() {
        System.out.println("Mana actual: " + mana);
    }

    public void recargarMana() {
        mana += 20;
    }
}
