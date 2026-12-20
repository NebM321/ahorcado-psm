package ahorcadopsm;

import java.util.Scanner;

public class AhorcadoPSM {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Menú de selección del modo de juego.
        System.out.println("JUEGO DEL AHORCADO");
        System.out.println("1. Modo individual");
        System.out.println("2. Modo competición");

        System.out.print("Selecciona una opción: ");
        String opcion = teclado.nextLine();

        if (opcion.equals("1")) {
            modoIndividual(teclado);

        } else if (opcion.equals("2")) {
            modoCompeticion(teclado);

        } else {
            System.out.println("Opción incorrecta");
        }

        teclado.close();
    }

    // Modo original de la versión 1.0.
    public static void modoIndividual(Scanner teclado) {

        Ahorcado juego = new Ahorcado();

        jugarPartida(teclado, juego);
    }

    // Nuevo modo de la versión 1.1.
    public static void modoCompeticion(Scanner teclado) {

    int jugadorPalabra = 1;
    int jugadorAdivina = 2;

    for (int partida = 1; partida <= 5; partida++) {

        System.out.println("\nPARTIDA " + partida);

        System.out.println("Jugador " + jugadorPalabra
                + ", introduce la palabra secreta:");

        String palabra = teclado.next().toLowerCase();

        // Desplazamos la palabra fuera de la zona visible.
        ocultarPantalla();

        System.out.println("Turno del jugador "
                + jugadorAdivina);

        // Creamos una partida con la palabra introducida.
        Ahorcado juego = new Ahorcado(palabra);

        jugarPartida(teclado, juego);

        // Intercambiamos los roles.
        int auxiliar = jugadorPalabra;
        jugadorPalabra = jugadorAdivina;
        jugadorAdivina = auxiliar;
    }
}

    // Método común para ejecutar una partida.
    public static boolean jugarPartida(Scanner teclado,
                                      Ahorcado juego) {

        while (!juego.haPerdido() && !juego.haGanado()) {

            juego.mostrarPalabra();

            System.out.println("Intentos restantes: "
                    + juego.getIntentosRestantes());

            System.out.print("Introduce una letra: ");

            char letra = teclado.next()
                    .toLowerCase().charAt(0);

            if (juego.comprobarLetra(letra)) {

                System.out.println("Letra correcta");

            } else {

                System.out.println("Letra incorrecta");

                juego.registrarError();
                juego.mostrarAhorcado();
            }
        }

        if (juego.haGanado()) {

            juego.mostrarPalabra();
            System.out.println("¡Has ganado!");

        } else {

            System.out.println("¡Has perdido!");
        }

        System.out.println("La palabra era: "
                + juego.getPalabra());

        // Devuelve true si el jugador ha ganado.
        return juego.haGanado();
    }
    
    public static void ocultarPantalla() {

    for (int i = 0; i < 50; i++) {
        System.out.println();
    }
}
}