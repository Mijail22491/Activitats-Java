package multidimensionalArrays;

import arrays.arr;

public class scalarProduct {
    public static void main(String[] args) {
        
        int[][] a = {

            {2, 4, 2}, // a1
            {0, 1, 0}, // a2
            {2, 4, 8}, // a3

        };

        biarr.printByRowsInt(getScalarProduct(a, 4));

    }

    public static int[][] getScalarProduct(int[][] a, int k) {

        int[][] scalarProduct = new int[a.length][a[0].length];

        for (int y = 0; y < scalarProduct.length; y++) {
            for (int x = 0; x < scalarProduct[y].length; x++) {
                scalarProduct[y][x] = a[y][x] * k;
            }
        }

        return scalarProduct;

    }
}
