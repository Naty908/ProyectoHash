import java.util.LinkedList;

/**
 * Tabla Hash con Encadenamiento Separado.
 * Almacena objetos Registro.
 *
 * Métodos públicos requeridos:
 *  - insertRecord(Registro r)
 *  - Registro search(int id)
 *  - boolean delete(int id)
 *  - int getCollisions()
 */

public class HashTable {

    private LinkedList<Registro>[] table;
    private int tableSize;
    private int collisions = 0;
    private int elementCount = 0;

    @SuppressWarnings("unchecked")
    public HashTable(int size) {
        this.tableSize = size;
        table = new LinkedList[size];

        for (int i = 0; i < size; i++) {
            table[i] = new LinkedList<>();
        }
    }

    /** Función hash */
    private int hash(int key) {
        return Math.floorMod(key, tableSize);
    }

    public int getCollisions() {
        return collisions;
    }

    public int size() {
        return elementCount;
    }

    public int getTableSize() {
        return tableSize;
    }

    /** Inserta un registro */
    public boolean insertRecord(Registro r) {
        int idx = hash(r.getId());
        LinkedList<Registro> bucket = table[idx];

        if (!bucket.isEmpty()) {
            collisions++;   // Bucket no vacío = colisión
        }

        // Verificar duplicado
        for (Registro exist : bucket) {
            if (exist.getId() == r.getId()) {
                return false; // no insertar duplicados
            }
        }

        bucket.add(r);
        elementCount++;
        return true;
    }

    /** Busca un registro por id */
    public Registro search(int id) {
        int idx = hash(id);
        LinkedList<Registro> bucket = table[idx];

        for (Registro r : bucket) {
            if (r.getId() == id) {
                return r;
            }
        }

        return null;
    }

    /** Elimina un registro por id */
    public boolean delete(int id) {
        int idx = hash(id);
        LinkedList<Registro> bucket = table[idx];

        for (Registro r : bucket) {
            if (r.getId() == id) {
                bucket.remove(r);
                elementCount--;
                return true;
            }
        }

        return false;
    }

    /** Imprimir tabla completa (opcional) */
    public void printTable() {
        System.out.println("Tabla Hash (tamaño = " + tableSize + ")\n");
        for (int i = 0; i < tableSize; i++) {
            System.out.print("[" + i + "] -> ");
            if (table[i].isEmpty()) {
                System.out.println("<vacío>");
            } else {
                for (Registro r : table[i]) {
                    System.out.print("(" + r.getId() + ") ");
                }
                System.out.println();
            }
        }
    }
}


