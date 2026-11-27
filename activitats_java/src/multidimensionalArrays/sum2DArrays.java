package multidimensionalArrays;

public class sum2DArrays {
    
    public static void main(String[] args) {
        
        int[][] nums1 = {

            {1, 5, 8},
            {3, 2, 1},
            {7, 3, 12}

        };

        int[][] nums2 = {

            {3, 4, 7},
            {9, 1, 7},
            {2, 8, 2}

        };

        biarr.printByRowsInt(sum2DArrays(nums1, nums2));

    }

    public static int[][] sum2DArrays(int[][] arr1, int[][] arr2) {

        int[][] totalSum = new int[arr1.length][arr1[0].length];

        for (int y = 0; y < totalSum.length; y++) {
            for (int x = 0; x < totalSum[0].length; x++) {
                totalSum[y][x] = arr1[y][x] + arr2[y][x];
            }
        }

        return totalSum;

    }

}
