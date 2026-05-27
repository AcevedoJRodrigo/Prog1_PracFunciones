package actividades;

import java.util.Scanner;
import java.util.logging.Logger;

public class Ejercicio2 {

    private static final Logger logger = Logger.getLogger(Ejercicio2.class.getName());
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int cantidadPartidos = sc.nextInt();

        int[][] pronosticos = new int[cantidadPartidos][2];
        int[][] reales = new int[cantidadPartidos][2];

        cargarGoles(pronosticos, reales);

        int totalPuntaje = calcularTotalPuntaje(pronosticos, reales);
        int aciertosCompletos = contarAciertosCompletos(pronosticos, reales);

        logger.info("Puntaje total de la jornada: " + totalPuntaje);
        logger.info("Aciertos completos (90 puntos): " + aciertosCompletos);
    }

    public static void cargarGoles(int[][] pronosticos, int[][] reales) {
        for (int i = 0; i < pronosticos.length; i++) {
            pronosticos[i][0] = sc.nextInt();
            pronosticos[i][1] = sc.nextInt();
            reales[i][0] = sc.nextInt();
            reales[i][1] = sc.nextInt();
        }
    }

    public static int calcularPuntajePartido(int pronLoc, int pronVis, int realLoc, int realVis) {
        int puntaje = 0;

        boolean resultadoCorrecto = (pronLoc > pronVis && realLoc > realVis) ||
                (pronLoc < pronVis && realLoc < realVis) ||
                (pronLoc == pronVis && realLoc == realVis);

        if (resultadoCorrecto) {
            puntaje += 50;
        }
        if (pronLoc == realLoc) {
            puntaje += 20;
        }
        if (pronVis == realVis) {
            puntaje += 20;
        }

        return puntaje;
    }

    public static int calcularTotalPuntaje(int[][] pronosticos, int[][] reales) {
        int total = 0;
        for (int i = 0; i < pronosticos.length; i++) {
            total += calcularPuntajePartido(
                    pronosticos[i][0], pronosticos[i][1],
                    reales[i][0], reales[i][1]
            );
        }
        return total;
    }

    public static int contarAciertosCompletos(int[][] pronosticos, int[][] reales) {
        int contador = 0;
        for (int i = 0; i < pronosticos.length; i++) {
            int puntaje = calcularPuntajePartido(
                    pronosticos[i][0], pronosticos[i][1],
                    reales[i][0], reales[i][1]
            );
            if (puntaje == 90) {
                contador++;
            }
        }
        return contador;
    }
}