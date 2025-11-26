//package ProyectoHash.src;

public class HashFunctions {

    // Hash base
    public static int h1(int key, int size) {
        return key % size;
    }

    // Hash secundario para hashing doble
    public static int h2(int key, int size) {
        // Debe ser impar y menor al tamaño
        return 1 + (key % (size - 1));
    }
}
