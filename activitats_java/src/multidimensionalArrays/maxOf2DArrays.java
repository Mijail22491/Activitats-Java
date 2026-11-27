package multidimensionalArrays;

public class maxOf2DArrays {
    
    public static void main(String[] args) {
        
        int[][] nums1 = {

            {94, 5, 8},
            {3, 2, 1},
            {7, 3, 12}

        };

        System.out.println(max(nums1));

    }

    public static int max(int[][] a) {

        int max = a[0][0];

        for (int y = 0; y < a.length; y++) {
            for (int x = 0; x < a.length; x++) {
                if (a[y][x] > max) {
                    max = a[y][x];
                }
            }
        }

        return max;

    }

}
