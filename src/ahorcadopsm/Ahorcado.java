
package ahorcadopsm;

import java.util.Random;

public class Ahorcado {

    private String[] palabras = {
        "java", "ordenador", "programa", "teclado", "pantalla"
    };

    private String palabra;
    private char[] oculta;
    private int errores;

    public Ahorcado() {
        errores = 0;
        seleccionarPalabra();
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
}
