package arrays;

public class powersArray {
    public static void main(String[] args) {
        arr.printIntArray(getPows(2, 10));
    }

    public static int[] getPows(int base, int range) {

        int[] arr = new int[range];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = Math.powExact(base, i);
        }

        return arr; 
    }
}
