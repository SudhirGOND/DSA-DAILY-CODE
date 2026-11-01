import java.util.Arrays;

public class PRIME_NUMBER {


    static void sieve(int n) {

        boolean[] isPrime = new boolean[n + 1];

        Arrays.fill(isPrime, true);

        isPrime[0] = false;
        if (n >= 1) {
            isPrime[1] = false;
        }

        for (int i = 2; i  <= n/i; i++) { //// marking current element -> uske aage k multiples (! prime honge)
            if (isPrime[i]) {

//                for (int j = i * 2; j <= n; j += i) {
                for (int j = i * i; j <= n; j = j + i) {  /// ye line optimized hain --> skip krr deta phle smalller number se marked jo rhte j ke multiples

                    isPrime[j] = false;
                }
            }
        }

        // Print all prime numbers
        for (int i = 2; i <= n; i++) {

            if (isPrime[i]) {
                System.out.println(i + " ");
            }
        }
    }

    public static void main(String[] args) {

        sieve(1000000);
    }
}

