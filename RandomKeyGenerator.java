import java.util.Random;

public class RandomKeyGenerator {

    public static int[] generateRandomKeys(int n) {
        Random r = new Random();
        int[] keys = new int[n];

        for (int i = 0; i < n; i++) {
            keys[i] = r.nextInt(10000); // claves aleatorias de 0–9999
        }

        return keys;
    }
}
