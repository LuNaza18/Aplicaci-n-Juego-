package Juego;

import java.util.InputMismatchException;
import java.util.Scanner;

/*
 * Clase principal de la aplicación.
 * Permite al usuario seleccionar distintos juegos desde el menú
 * y además realiza la ejecución de cada uno de ellos.
 */
public class Menu {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        String opcion;

        do {

            generarRenglon();

            System.out.println("JUEGOS DE CONSOLA");
            System.out.println("1. Adivinar Número");
            System.out.println("2. Piedra Papel Tijera");
            System.out.println("3. Salir");

            generarRenglon();

            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextLine();

            generarRenglon();

            /*
             * Menú principal de la aplicación.
             * Según la opción seleccionada por el usuario,
             * se ejecuta el juego correspondiente.
             */
            switch(opcion) {

                case "1":

                    jugarAdivinanza();
                    break;

                case "2":

                    jugarPiedraPapelTijera();
                    break;

                case "3":

                    System.out.println("Saliendo del programa...");
                    break;

                default:

                    System.out.println("Opción inválida.");
            }

        } while(!opcion.equals("3"));

        scanner.close();
    }

    /*
     * Método que ejecuta el juego de adivinar el número.
     * El usuario debe descubrir un número aleatorio generado
     * por el sistema dentro de una cantidad limitada de intentos.
     */
    public static void jugarAdivinanza() {

        JuegoaAdivinanza juego = new JuegoaAdivinanza(5);

        int intento;
        boolean ganador = false;

       
        System.out.println("Debes adivinar un número entre 1 y 100.");

        // Muestra la cantidad máxima de intentos disponibles.
        System.out.println("Tienes " + juego.getIntentosMaximos() + " intentos.");

        /*
         * Recorre todos los intentos permitidos y compara
         * el número ingresado por el usuario con el número secreto.
         */
        for(int i = 1; i <= juego.getIntentosMaximos(); i++) {
        	
            System.out.print("Intento " + i + ": ");

            intento = obtenerInt();

            /*
             * Verifica si el número ingresado es correcto.
             * Si acierta, finaliza la partida.
             * En caso contrario, muestra una pista.
             */
            if(juego.verificarIntento(intento)) {

                System.out.println("---------------------------------------------");
                System.out.println("¡FELICIDADES! Adivinaste el número.");
                System.out.println("---------------------------------------------");

                ganador = true;
                break;

            } else {
               
                System.out.println(juego.pista(intento));
                System.out.println("---------------------------------------------"); 
            }
        }

        /*
         * Si el usuario no adivina el número dentro de los intentos
         * permitidos, se informa la derrota y se muestra el número secreto.
         */
        if(ganador == false) {

            System.out.println("---------------------------------------------");
            System.out.println("PERDISTE :( .");
            System.out.println("El número era: " + juego.getNumeroSecreto());
  
        }

        generarRenglon();
    }

    /*
     * Este juego no habia que hacerlo, pero para probar lo hice. 
    
     * Método que ejecuta el juego Piedra, Papel o Tijera.
     * El usuario selecciona una opción y la computadora
     * genera una jugada aleatoria para determinar el ganador.
     */
    public static void jugarPiedraPapelTijera() {

        JuegoPiedraPapelTijera juego = new JuegoPiedraPapelTijera();

        System.out.println("---------------------------------------------");
        System.out.println("PIEDRA PAPEL TIJERA");
        System.out.println("---------------------------------------------");
        System.out.println("1. Piedra");
        System.out.println("2. Papel");
        System.out.println("3. Tijera");
        System.out.println("---------------------------------------------");
        System.out.println("Eligir una opción: ");
        
        // Guarda la opción seleccionada por el usuario.
        int opcionJugador = obtenerInt();

        // Muestra la elección del usuario.
        System.out.println("Tu elección: " + juego.obtenerNombre(opcionJugador));
        
        // Muestra la opción seleccionada por la computadora.
        System.out.println("Computadora: " + juego.obtenerNombre(juego.getJugadaPC()));

        // Muestra el resultado final de la partida.
        System.out.println(juego.determinarGanador(opcionJugador));

        generarRenglon();
    }

    /*
     * Método utilizado para validar la entrada de números enteros.
     * Si el usuario ingresa letras o símbolos, se captura la excepción
     * y se solicita nuevamente el dato sin detener la aplicación.
     */
    private static int obtenerInt() {

        int valor = 0;
        boolean correcto = false;

        while(valor == 0) {

            try {

                valor = scanner.nextInt();
                scanner.nextLine();

                correcto = true;

            } catch(InputMismatchException e) {
            	
                System.out.println("Debe ingresar un número.");
                System.out.println("---------------------------------------------");
                scanner.next();
           
                System.out.print("Ingrese nuevamente: ");
              
            }
        }

        return valor;
    }

    /*
     * Genera una línea separadora para mejorar la visualización
     * y organización de la información en la consola.
     */
    public static void generarRenglon() {

        System.out.println("____________________________");
    }
}