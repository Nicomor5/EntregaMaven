package es.iesguzmanes;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import es.iesguzmanes.utilidades.Calculadora;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Iniciando aplicación principal...");

        int resultado = Calculadora.sumar(2, 3);
        logger.info("El resultado de sumar 2 + 3 es: " + resultado);

        logger.info("Aplicación finalizada.");
    }
}
