package actividades;

import java.util.Scanner;
import java.util.logging.Logger;

public class Ejercicio1 {

    private static final Logger logger = Logger.getLogger(Ejercicio1.class.getName());
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        double[] tiempos = new double[7];

        cargarTiempos(tiempos);

        double promedio = calcularPromedioTiempo(tiempos);
        double mejor = buscarMejorTiempo(tiempos);
        double peor = buscarPeorTiempo(tiempos);
        int altaVelocidad = contarDiasAltaVelocidad(tiempos);

        logger.info("Tiempo promedio de la semana: " + promedio + " minutos");
        logger.info("Mejor tiempo: " + mejor + " minutos");
        logger.info("Peor tiempo: " + peor + " minutos");
        logger.info("Días con alta velocidad: " + altaVelocidad);
    }

    public static void cargarTiempos(double[] tiempos) {
        for (int i = 0; i < tiempos.length; i++) {
            double tiempo;
            do {
                tiempo = sc.nextDouble();
            } while (tiempo < 10 || tiempo > 180);
            tiempos[i] = tiempo;
        }
    }

    public static double calcularPromedioTiempo(double[] tiempos) {
        double suma = 0;
        for (double t : tiempos) {
            suma += t;
        }
        return suma / tiempos.length;
    }

    public static double buscarMejorTiempo(double[] tiempos) {
        double mejor = tiempos[0];
        for (double t : tiempos) {
            if (t < mejor) {
                mejor = t;
            }
        }
        return mejor;
    }

    public static double buscarPeorTiempo(double[] tiempos) {
        double peor = tiempos[0];
        for (double t : tiempos) {
            if (t > peor) {
                peor = t;
            }
        }
        return peor;
    }

    public static int contarDiasAltaVelocidad(double[] tiempos) {
        int contador = 0;
        for (double t : tiempos) {
            if (t < 40) {
                contador++;
            }
        }
        return contador;
    }
}