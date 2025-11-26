import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Proyecto: Tablas Hash (Encadenamiento Separado) ===");
        System.out.println("Se generarán 100 claves aleatorias y se insertarán en la tabla.\n");

        System.out.print("Ingresa el tamaño de la tabla: ");
        int size = sc.nextInt();

        // Crear tabla
        HashTable table = new HashTable(size);

        // Ejecutar experimento
        Experiment exp = new Experiment();
        exp.runExperiment(table);

        // Imprimir resultados
        System.out.println("\n=== Resultados del experimento ===");
        System.out.println("Método: Encadenamiento separado");
        System.out.println("Colisiones totales: " + table.getCollisions());
        System.out.println("Llaves insertadas: " + table.size());

        sc.close();
    }
}
