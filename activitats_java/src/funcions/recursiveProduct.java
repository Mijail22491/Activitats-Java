package funcions;

public class recursiveProduct {
    public static void main(String[] args) {
        System.out.println(product(5, 1));
    }

    public static int product(int a, int b) {
        if (b == 0 || a == 0) {
            return 0;
        }

        if (b == 1 || a == 1) {
            return a;
        }

        return product(a, b - 1) + a;
    }
}
