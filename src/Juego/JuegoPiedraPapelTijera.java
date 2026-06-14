package Juego;

import java.util.Random;

/*
 * Esta clase se encarga de realizar el juego Piedra, Papel o Tijera.
 * Además, genera una jugada aleatoria para la computadora y determina
 * el resultado de la partida.
 */
public class JuegoPiedraPapelTijera {

    private int jugadaPC;

    public JuegoPiedraPapelTijera() {

        /*
         * Acá se genera de forma aleatoria la jugada de la computadora.
         * Los valores posibles son:
         * 1 = Piedra
         * 2 = Papel
         * 3 = Tijera
         */
        Random random = new Random();
        jugadaPC = random.nextInt(3) + 1;
    }

    /*
     * Devuelve la jugada generada para la computadora.
     */
    public int getJugadaPC() {
    	
        return jugadaPC;
    }

    /*
     * Convierte el número de la opción seleccionada
     * en su nombre correspondiente.
     */
 
    public String obtenerNombre(int opcion) {
    	System.out.println("---------------------------------------------");
    	switch(opcion) {

            case 1:
                return "Piedra";

            case 2:
                return "Papel";

            case 3:
                return "Tijera";

            default:
                return "";
        }
    }

    /*
     * Determina el resultado de la partida comparando
     * la jugada del usuario con la jugada de la computadora.
     *
     * Retorna:
     * - "Empate" si ambos eligieron la misma opción.
     * - "Ganaste" si el usuario vence a la computadora.
     * - "Perdiste" si la computadora vence al usuario.
     */
    public String determinarGanador(int jugador) {
    	System.out.println("---------------------------------------------");

        // Verifica si ambos eligieron la misma opción.
        if(jugador == jugadaPC) {
            return "Empate";
        }

        /*
         * Evalúa las combinaciones ganadoras para el usuario:
         * Piedra vence a Tijera.
         * Papel vence a Piedra.
         * Tijera vence a Papel.
         */
        if((jugador == 1 && jugadaPC == 3) || (jugador == 2 && jugadaPC == 1)
        		|| (jugador == 3 && jugadaPC == 2)) {

            return "Ganaste";
        }

        // Si no hubo empate ni victoria del usuario, gana la computadora.
        return "Perdiste";
    }
}