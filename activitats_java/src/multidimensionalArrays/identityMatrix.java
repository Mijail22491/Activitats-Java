package multidimensionalArrays;

public class identityMatrix {
    public static void main(String[] args) {
        biarr.printByRowsInt(createIdentityMatrix(10));
    }

    public static int[][] createIdentityMatrix(int n) {

        int[][] iMatrix = new int[n][n];

        for (int y = 0; y < iMatrix.length; y++) {
            iMatrix[y][y] = 1;
        }

        return iMatrix;

    }
}
