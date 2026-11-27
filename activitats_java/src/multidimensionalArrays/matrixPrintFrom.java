package multidimensionalArrays;

public class matrixPrintFrom {
    public static void main(String[] args) {
        
        int[][] nums = {

            {1, 5, 8, 3},
            {3, 2, 1, 8},
            {7, 3, 12, 5}

        };


        printMatrixFrom(nums, 0, 12);

    }

    public static void printMatrixFrom(int[][] arr, int min, int max) {

        for (int y = 0; y < arr.length; y++) {
            for (int x = 0; x < arr[y].length; x++) {
                if (arr[y][x] >= min && arr[y][x] <= max) {
                    System.out.println(arr[y][x] + " - (" + y + ", " + x + ")");
                }
            }
        }

    }

}
