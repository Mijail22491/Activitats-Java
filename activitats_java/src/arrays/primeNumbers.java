package arrays;

public class primeNumbers {
    
    public static void main(String[] args) {
        arr.printIntArray(primeList(1000));
    }

    public static int[] primeList(int l) {
        int[] pList = new int[l];

        int primes = 0;
        int i = 2;

        while (primes < l) {
            
            if (isPrime(i)) {
                pList[primes] = i;
                primes++;
            }

            i++;
        }

        return pList;

    }

    public static boolean isPrime(int n) {
        
        if (n <= 1) {
            return false;
        }
        
        for (int i = n; i > 2; i--) {
            if (n % (i - 1) == 0) {
                return false;
            }
        }

        return true;

    }

    public static boolean isPrimeRecursive(int n, int divisor) {

        divisor--;

        if (n <= 1) {
            return false;
        }

        if (divisor <= 1) {
            return true;
        }

        if ((n % divisor) == 0) {
            return false;
        }

        return isPrimeRecursive(n, divisor);

    }

}
