import java.util.Scanner;

public class Personaje {

    private String nombre;
    private int edad;
    private String raza;
    private int nivel;

    public static int totalPersonajes = 0;

    public Personaje() {
        totalPersonajes++;
    }

    public Personaje(String nombre, int edad, String raza, int nivel) {
        this.nombre = nombre;
        this.edad = edad;
        this.raza = raza;
        this.nivel = nivel;
        totalPersonajes++;
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Raza: " + raza);
        System.out.println("Nivel: " + nivel);
    }

    public void saludar() {
        System.out.println("El personaje " + nombre + " saluda al reino");
    }

    public void subirNivel() {
        nivel++;
    }

    public void entrenar() {
        nivel += 2;
    }

    public String getNombre() {
        return nombre;
    }
}

class Mago extends Personaje {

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

class Guerrero extends Personaje {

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

class PedirDatos {

    Scanner sc = new Scanner(System.in);

    public String pedirString(String mensaje) {
        System.out.print(mensaje + " ");
        return sc.next();
    }

    public int pedirInt(String mensaje) {
        System.out.print(mensaje + " ");
        return sc.nextInt();
    }
}

class Main {

    public static void main(String[] args) {

        PedirDatos pd = new PedirDatos();

        System.out.println("1 Crear Mago");
        System.out.println("2 Crear Guerrero");
        System.out.println("3 Mostrar total de personajes");

        int opcion = pd.pedirInt("Seleccione una opcion:");

        if (opcion == 1) {

            String nombre = pd.pedirString("Nombre:");
            int edad = pd.pedirInt("Edad:");
            String raza = pd.pedirString("Raza:");
            int nivel = pd.pedirInt("Nivel:");
            String tipoMagia = pd.pedirString("Tipo de magia:");
            int mana = pd.pedirInt("Mana:");

            Mago m = new Mago(nombre, edad, raza, nivel, tipoMagia, mana);

            m.mostrarInfo();
            m.saludar();
            m.lanzarHechizo();
            m.mostrarMana();

        } else if (opcion == 2) {

            String nombre = pd.pedirString("Nombre:");
            int edad = pd.pedirInt("Edad:");
            String raza = pd.pedirString("Raza:");
            int nivel = pd.pedirInt("Nivel:");
            String arma = pd.pedirString("Arma:");
            int fuerza = pd.pedirInt("Fuerza:");

            Guerrero g = new Guerrero(nombre, edad, raza, nivel, arma, fuerza);

            g.mostrarInfo();
            g.saludar();
            g.atacar();
            g.entrenarFuerza();
            g.mostrarFuerza();

        } else if (opcion == 3) {

            System.out.println("Total de personajes creados: " + Personaje.totalPersonajes);

        } else {

            System.out.println("Opcion no valida");
        }
    }
}

