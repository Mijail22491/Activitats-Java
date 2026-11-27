package arrays;

import funcions.bocata;

public class totCeros {
    public static void main(String[] args) {
        int[] array1 = {1, 0, 0, 8, 0, 6};
        int[] array2 = {0, 0, 0, 0, 0, 0};

        System.out.println(allZeros(array1));
        System.out.println(allZeros(array2));

    }

    public static boolean allZeros(int[] array) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] != 0) {
                return false;
            }
        }
        return true;
    }
}
