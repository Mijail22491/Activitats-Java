package multidimensionalArrays;

public class biarr {

    public static void printAscendingDiagonalString(String[][] arr) {

        System.out.print("[");

        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                System.out.print(arr[(arr.length - 1) - i][i]);  
            }
            else {
                System.out.print(arr[(arr.length - 1) - i][i] + ", ");
            }
        }

        System.out.print("]");

    }

    public static void printAscendingDiagonalInt(int[][] arr) {

        System.out.print("[");

        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                System.out.print(arr[(arr.length - 1) - i][i]);  
            }
            else {
                System.out.print(arr[(arr.length - 1) - i][i] + ", ");
            }
        }

        System.out.print("]");

    }

    public static void printDescendingDiagonalString(String[][] arr) {

        System.out.print("[");

        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                System.out.print(arr[i][i]);  
            }
            else {
                System.out.print(arr[i][i] + ", ");
            }
        }

        System.out.print("]");

    }

    public static void printDescendingDiagonalInt(int[][] arr) {

        System.out.print("[");

        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                System.out.print(arr[i][i]);  
            }
            else {
                System.out.print(arr[i][i] + ", ");
            }
        }

        System.out.print("]");

    }

    public static void printByColumnsString(String[][] arr) {

        for (int i = 0; i < arr[0].length; i++) {
            System.out.print("[");
            for (int j = 0; j < arr.length; j++) {

                if (j == arr[0].length - 1) {
                    System.out.print(arr[j][i]);
                }
                else {
                    System.out.print(arr[j][i] + ", ");
                }
                
                    
            }
            System.out.print("] ");
        }
    }
    
    public static void printByColumnsInt(int[][] arr) {

        for (int i = 0; i < arr[0].length; i++) {
            System.out.print("[");
            for (int j = 0; j < arr.length; j++) {

                if (j == arr[0].length - 1) {
                    System.out.print(arr[j][i]);
                }
                else {
                    System.out.print(arr[j][i] + ", ");
                }
                
                    
            }
            System.out.print("] ");
        }
    }

    public static void printByRowsChar(char[][] arr) {

        System.out.print("   1  2  3\n");

        for (int i = 0; i < arr.length; i++) {
            System.out.print((i + 1) + " [");
            for (int j = 0; j < arr[i].length; j++) {
                
                if (j == arr[i].length - 1) {
                    System.out.print(arr[i][j]);
                }
                else {
                    System.out.print(arr[i][j] + "  ");
                }
                    
            }
            System.out.print("]\n");
        }
    }

    public static void printByRowsString(String[][] arr) {

        for (int i = 0; i < arr.length; i++) {
            System.out.print("[");
            for (int j = 0; j < arr[i].length; j++) {
                
                if (j == arr[i].length - 1) {
                    System.out.print(arr[i][j]);
                }
                else {
                    System.out.print(arr[i][j] + ", ");
                }
                    
            }
            System.out.print("]\n");
        }
    }

    public static void printByRowsInt(int[][] arr) {

        for (int i = 0; i < arr.length; i++) {
            System.out.print("[");
            for (int j = 0; j < arr[i].length; j++) {
                
                if (j == arr[i].length - 1) {
                    System.out.print(arr[i][j]);
                }
                else {
                    System.out.print(arr[i][j] + ", ");
                }
                    
            }
            System.out.print("]\n");
        }
    }


}
