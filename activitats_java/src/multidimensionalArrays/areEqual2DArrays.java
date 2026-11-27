package multidimensionalArrays;

public class areEqual2DArrays {
    
    public static void main(String[] args) {
        
        int[][] nums1 = {

            {1, 5, 8},
            {3, 2, 1},
            {7, 3, 12}

        };

        int[][] nums2 = {

            {1, 5, 8},
            {3, 2, 1},
            {7, 3, 12}

        };

        System.out.println(areEqualInt(nums1, nums2));

    }

    public static boolean areEqualInt(int[][] a, int[][] b) {

        if (a.length != b.length) {
            return false;
        }

        for (int y = 0; y < b.length; y++) {
            if (a[y].length != b[y].length) {
                return false;
            }

            for (int x = 0; x < a[y].length; x++) {
                if (a[y][x] != b[y][x]) {
                    return false;
                }
            }

        }

        return true;

    }

}
