package funcions;

public class MCD {
    public static void main(String[] args) {
        
        int n1 = 1000005;
        int n2 = 2000015;
        System.out.println(recursiveGetMCD(n1, n2));

    }

    public static int getMCD(int n1, int n2) {
        int m = Math.min(n1, n2);

        for (int i = m; i >= 1; i--) {
            if (n1 % i == 0 && n2 % i == 0) {
                return i;
            }
        }
        return 1;
    }

    public static int recursiveGetMCD(int a, int b) {
        int min = Math.min(a, b);
        int max = Math.max(a, b);

        if (max % min == 0) {
            return min;
        }

        return recursiveGetMCD(min, max % min);
    }

}
