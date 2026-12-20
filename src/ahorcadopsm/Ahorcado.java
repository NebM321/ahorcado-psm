
package ahorcadopsm;
import java.util.HashSet;
import java.util.Set;
import java.util.Random;

public class Ahorcado {

    private String[] palabras = {
        "java", "ordenador", "programa", "teclado", "pantalla"
    };

    private String palabra;
    private char[] oculta;
    private int errores;
    // Guarda las letras que ya ha introducido el jugador.
    private Set<Character> letrasUsadas = new HashSet<>();

    public Ahorcado() {
        errores = 0;
        seleccionarPalabra();
        inicializarPalabra();
    }
    
    // Constructor para el modo de dos jugadores.
public Ahorcado(String palabra) {

    // Inicializamos el contador de errores.
    errores = 0;

    // Guardamos la palabra introducida por el jugador.
    this.palabra = palabra.toLowerCase();

    // Ocultamos las letras mediante guiones.
    inicializarPalabra();
}

    public void seleccionarPalabra() {
        Random random = new Random();
        palabra = palabras[random.nextInt(palabras.length)];
    }

    public void inicializarPalabra() {
        oculta = new char[palabra.length()];

        for (int i = 0; i < oculta.length; i++) {
            oculta[i] = '_';
        }
    }

    public void mostrarPalabra() {
        for (int i = 0; i < oculta.length; i++) {
            System.out.print(oculta[i] + " ");
        }

        System.out.println();
    }
    public boolean comprobarLetra(char letra) {

    boolean acierto = false;

    for (int i = 0; i < palabra.length(); i++) {

        if (palabra.charAt(i) == letra) {
            oculta[i] = letra;
            acierto = true;
        }
    }

    return acierto;
}
    
    public void registrarError() {
    errores++;
}

public int getIntentosRestantes() {
    return 6 - errores;
}

public boolean haPerdido() {
    return errores >= 6;
}

    
public void mostrarAhorcado() {

    System.out.println(" +---+");
    System.out.println(" |   |");

    if (errores >= 1)
        System.out.println(" O   |");
    else
        System.out.println("     |");

    if (errores >= 4)
        System.out.println("/|\\  |");
    else if (errores >= 3)
        System.out.println("/|   |");
    else if (errores >= 2)
        System.out.println(" |   |");
    else
        System.out.println("     |");

    if (errores >= 6)
        System.out.println("/ \\  |");
    else if (errores >= 5)
        System.out.println("/    |");
    else
        System.out.println("     |");

    System.out.println("     |");
    System.out.println("======");
}
    public boolean haGanado() {

    for (int i = 0; i < oculta.length; i++) {
        if (oculta[i] == '_') {
            return false;
        }
    }

    return true;
}

public String getPalabra() {
    return palabra;
}

// Comprueba si una letra ya se ha utilizado.
public boolean letraRepetida(char letra) {

    if (letrasUsadas.contains(letra)) {
        return true;
    }

    letrasUsadas.add(letra);

    return false;
}

}
