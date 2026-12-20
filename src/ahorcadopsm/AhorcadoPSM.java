package ahorcadopsm;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;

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

    // Marcador de los dos jugadores.
    int victorias1 = 0;
    int victorias2 = 0;

    // Máximo cinco partidas.
    // Termina cuando un jugador consigue tres victorias.
    for (int partida = 1; partida <= 5
            && victorias1 < 3 && victorias2 < 3; partida++) {

        System.out.println("\nPARTIDA " + partida);

        System.out.println("Jugador " + jugadorPalabra
                + ", introduce la palabra secreta:");

        JPasswordField campo = new JPasswordField();

        int opcion = JOptionPane.showConfirmDialog(
                null, campo,
                "Jugador " + jugadorPalabra + ": introduce la palabra secreta",
                JOptionPane.OK_CANCEL_OPTION);

        if (opcion != JOptionPane.OK_OPTION) {
            return;
        }

        String palabra = new String(campo.getPassword()).toLowerCase();

        if (!palabra.matches("\\p{L}+")) {
            System.out.println("Palabra no válida");
            partida--;
            continue;
        }

        System.out.println("Turno del jugador "
                + jugadorAdivina);

        Ahorcado juego = new Ahorcado(palabra);

        // Comprobamos si el jugador que adivina ha ganado.
        boolean ganado = jugarPartida(teclado, juego);

        int ganador;

        if (ganado) {
            ganador = jugadorAdivina;
        } else {
            ganador = jugadorPalabra;
        }

        // Actualizamos el marcador.
        if (ganador == 1) {
            victorias1++;
        } else {
            victorias2++;
        }

        System.out.println("\nGanador de la partida: "
                + "Jugador " + ganador);

        System.out.println("MARCADOR");
        System.out.println("Jugador 1: " + victorias1);
        System.out.println("Jugador 2: " + victorias2);

        // Intercambiamos los roles.
        int auxiliar = jugadorPalabra;
        jugadorPalabra = jugadorAdivina;
        jugadorAdivina = auxiliar;
    }

    // Mostramos el ganador de la competición.
    System.out.println("\nFIN DE LA COMPETICIÓN");

    if (victorias1 > victorias2) {
        System.out.println("¡El jugador 1 es el ganador!");
    } else {
        System.out.println("¡El jugador 2 es el ganador!");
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

            String entrada = teclado.next().toLowerCase();

            // Comprobamos que se ha introducido una sola letra.
            if (entrada.length() != 1 || !Character.isLetter(entrada.charAt(0))) {
                System.out.println("Debes introducir una letra válida");
                continue;
            }

            char letra = entrada.charAt(0);

            // Comprobamos si la letra ya se ha utilizado.
            if (juego.letraRepetida(letra)) {

             System.out.println("Ya has introducido esta letra");

                // Volvemos al principio del while.
                continue;
}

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