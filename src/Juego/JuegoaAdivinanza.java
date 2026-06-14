package Juego;

import java.util.Random;

public class JuegoaAdivinanza {

    // Se genera un número aleatorio que el jugador debe adivinar
    private int numeroSecreto;

    // Para generar la cantidad máxima de intentos permitidos
    private int intentosMaximos;

    /**
     * Constructor de la clase.
     * Recibe la cantidad máxima de intentos y genera
     * un número aleatorio entre 1 y 100.
     */
    public JuegoaAdivinanza(int intentosMaximos) {

        this.intentosMaximos = intentosMaximos;

        Random random = new Random();

        // Genera un número aleatorio entre 1 y 100
        numeroSecreto = random.nextInt(100) + 1;
    }

    /**
     * Verifica si el número ingresado por el usuario
     * coincide con el número secreto.
     *
     * True si acertó, false en caso contrario.
     */
    public boolean verificarIntento(int numero) {

        return numero == numeroSecreto;
    }

    /**
     * Devuelve el número secreto generado.
     */
    public int getNumeroSecreto() {
        return numeroSecreto;
    }

    /**
     * Devuelve la cantidad máxima de intentos permitidos.
     *
     */
    public int getIntentosMaximos() {
        return intentosMaximos;
    }

    /**
     * Se genera una pista para ayudar al jugador.
     * Indica si el número ingresado es mayor o menor
     * que el número secreto.
     */
    public String pista(int numero) {

        // Si el número ingresado es menor al secreto
        if(numero < numeroSecreto) {
        	
            return "El número aleatorio es mayor";
            
        }

        // Si el número ingresado es mayor al secreto
        return "El número aleatorio es menor.";
    }
}