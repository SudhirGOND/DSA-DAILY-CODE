
public class CP_NumTheory {


    static final long MOD = 1_000_000_007L;

    // GCD - Iterative Euclidean Algorithm
    static long gcd(long a, long b) {

        while (b != 0) {

            long rem = a % b;

            a = b;
            b = rem;
        }

        return a;
    }

    // LCM
    static long lcm(long a, long b) {

        if (a == 0 || b == 0) {
            return 0;
        }

        return Math.abs((a / gcd(a, b)) * b);
    }

    // Normalize Modulo
    static long normalize(long a, long mod) {

        return ((a % mod) + mod) % mod;
    }

    // Modular Addition
    static long modAdd(long a, long b, long mod) {

        return (normalize(a, mod) +
                normalize(b, mod)) % mod;
    }

    // Modular Subtraction
    static long modSub(long a, long b, long mod) {

        return (normalize(a, mod) -
                normalize(b, mod) + mod) % mod;
    }

    // Modular Multiplication
    static long modMul(long a, long b, long mod) {

        return (normalize(a, mod) *
                normalize(b, mod)) % mod;
    }

    // Binary Exponentiation
    static long modPow(long a, long b, long mod) {

        a = normalize(a, mod);

        long ans = 1 % mod;

        while (b > 0) {

            if ((b & 1) == 1) {

                ans = (ans * a) % mod;
            }

            a = (a * a) % mod;

            b >>= 1;
        }

        return ans;
    }

    // Modular Inverse
    // Requires prime MOD and a % MOD != 0
    static long modInverse(long a) {

        return modPow(a, MOD - 2, MOD);
    }




    public static void main(String[] args) {

        System.out.println(gcd(48, 18));

        System.out.println(lcm(12, 18));

        System.out.println(modAdd(10, 20, MOD));

        System.out.println(modSub(5, 8, MOD));

        System.out.println(modMul(10, 20, MOD));

        System.out.println(modPow(2, 10, MOD));

        System.out.println(modInverse(3));
    }


}
