import java.util.Random;

public class Experiment {

    /**
     * Ejecuta el experimento usando una tabla hash proporcionada.
     * Inserta 100 claves aleatorias dentro de la tabla.
     */
    public void runExperiment(HashTable table) {

        Random rand = new Random();

        for (int i = 0; i < 100; i++) {

            // Generar una llave aleatoria positiva
            int key = rand.nextInt(10_000) + 1;

            // Crear un registro con ID y valor
Registro r = new Registro(key, "Valor " + key, "General", key * 10);
            // Insertar en la tabla
            table.insertRecord(r);
        }
    }
}
