
package ahorcadopsm;

import java.util.Scanner;

public class AhorcadoPSM {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Ahorcado juego = new Ahorcado();

        System.out.println("JUEGO DEL AHORCADO");

        while (!juego.haPerdido()) {

            juego.mostrarPalabra();

            System.out.println("Intentos restantes: "
                    + juego.getIntentosRestantes());

            System.out.print("Introduce una letra: ");
            char letra = teclado.next().toLowerCase().charAt(0);

            if (juego.comprobarLetra(letra)) {
                System.out.println("Letra correcta");
            } else {
                System.out.println("Letra incorrecta");
                juego.registrarError();
                juego.mostrarAhorcado();
            }
        }

        System.out.println("No quedan más intentos");
    }
}
