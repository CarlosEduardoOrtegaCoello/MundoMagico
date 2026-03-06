public class Main {

    public static void main(String[] args) {

        PedirDatos pd = new PedirDatos();

        boolean salir = false;

        while (!salir) {
            System.out.println("\n=== Registro de Personajes ===");
            System.out.println("1 - Crear Mago");
            System.out.println("2 - Crear Guerrero");
            System.out.println("3 - Mostrar total de personajes");
            System.out.println("4 - Salir");

            int opcion = pd.pedirInt("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    // Crear Mago
                    String nombreM = pd.pedirString("Nombre: ");
                    int edadM = pd.pedirInt("Edad: ");
                    String razaM = pd.pedirString("Raza: ");
                    int nivelM = pd.pedirInt("Nivel: ");
                    String tipoMagia = pd.pedirString("Tipo de magia: ");
                    int mana = pd.pedirInt("Mana: ");

                    Mago mago = new Mago(nombreM, edadM, razaM, nivelM, tipoMagia, mana);
                    mago.mostrarInfo();
                    mago.saludar();
                    mago.lanzarHechizo();
                    mago.mostrarMana();
                    break;

                case 2:
                    // Crear Guerrero
                    String nombreG = pd.pedirString("Nombre: ");
                    int edadG = pd.pedirInt("Edad: ");
                    String razaG = pd.pedirString("Raza: ");
                    int nivelG = pd.pedirInt("Nivel: ");
                    String arma = pd.pedirString("Arma: ");
                    int fuerza = pd.pedirInt("Fuerza: ");

                    Guerrero guerrero = new Guerrero(nombreG, edadG, razaG, nivelG, arma, fuerza);
                    guerrero.mostrarInfo();
                    guerrero.saludar();
                    guerrero.atacar();
                    guerrero.entrenarFuerza();
                    guerrero.mostrarFuerza();
                    break;

                case 3:
                    // Mostrar total de personajes
                    System.out.println("Total de personajes creados: " + Personaje.totalPersonajes);
                    break;

                case 4:
                    salir = true;
                    System.out.println("Adiós");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        }
    }
}