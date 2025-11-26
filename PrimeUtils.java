public class PrimeUtils {

    public static int nextPrime(int n) {
        while (!isPrime(n)) n++;
        return n;
    }

    private static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;

        for (int i = 5; i * i <= n; i += 6)
            if (n % i == 0 || n % (i + 2) == 0)
                return false;

        return true;
    }

    public static int calcularTamañoTabla(int N) {
        int estimado = (int) Math.ceil(N * 1.33);
        return nextPrime(estimado);
    }
}
