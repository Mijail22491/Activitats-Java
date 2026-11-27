package arrays;

public class arr {

    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 4};
        int[] nums2 = {5, 6, 7, 8};

        arr.printIntArray(zipArray(nums1, nums2)); 
    }

    public static void printStringArray(String[] array) {
        System.out.print("(");

        for (int i = 0; i < array.length; i++) {
            if (i == array.length - 1) {
                System.out.print(array[i]);
            }
            else {
                System.out.print(array[i] + ", ");
            }
        }

        System.out.print(")");
    }

    public static void printCharArray(char[] array) {
        System.out.print("(");

        for (int i = 0; i < array.length; i++) {
            if (i == array.length - 1) {
                System.out.print(array[i]);
            }
            else {
                System.out.print(array[i] + ", ");
            }
        }

        System.out.print(")");
    }

    public static void printIntArray(int[] array) {
        System.out.print("(");

        for (int i = 0; i < array.length; i++) {
            if (i == array.length - 1) {
                System.out.print(array[i]);
            }
            else {
                System.out.print(array[i] + ", ");
            }
        }

        System.out.print(")");
    }

    public static int[] range(int from, int to) {
        int[] arr = new int[to - from + 1];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = from + i;
        }

        return arr;
    }

    public static int[] cloneIntArray(int[] array) {
        int[] arr = new int[array.length];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = array[i];
        }

        return arr;

    }

    public static int[] reverseCloneIntArray(int[] array) {
        int[] arr = new int[array.length];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = array[array.length - i - 1];
        }

        return arr;

    }

    public static int[] subArray(int[] array, int from, int to) {
        int[] arr = new int[to - from + 1];

        // (0, 1, 2, 3, 4) -> (1 - 3) -> (1, 2, 3)

        for (int i = 0; i < arr.length; i++) {
            arr[i] = i + from;
        }

        return arr;
    }

    public static boolean equalArrays(int[] arr1, int[] arr2) {
        if (arr1.length != arr2.length) {
            return false;
        }

        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) {
                return false;
            }
        }

        return true;


    }

    public static int[] sumArrays(int[] arr1, int[] arr2) {
        
        int[] array = new int[arr1.length];
        
        for (int i = 0; i < arr1.length; i++) {
            array[i] = arr1[i] + arr2[i];
        }

        return array;
    }

    public static int[] concatArrays(int[] arr1, int[] arr2) {
        int fullLength = arr1.length + arr2.length;

        int[] array = new int[fullLength];

        for (int i = 0; i < fullLength; i++) {
            if (i < arr1.length) {
                array[i] = arr1[i];
            }
            else {
                array[i] = arr2[i - arr1.length];
            }
        }

        return array;
    }

    public static int[] zipArray(int[] arr1, int[] arr2) {
        
        int fullLength = arr1.length + arr2.length;
        int[] zip = new int[fullLength];
        
        // array 1 = {1, 2, 3, 4}
        // array 2 = {5, 6, 7, 8}
        // output = {1, 5, 2, 6, 3, 7, 4, 8} 

        int c = 0; // corresponding cell of both arrays.

        for (int i = 0; i < fullLength; i++) {
            
            if (i % 2 == 0) {
                zip[i] = arr1[c];
                
            }
            else {
                zip[i] = arr2[c];
                c++;
            }
            
        }

        return zip;
    }


    public static int[] bubbleSort(int[] array) {
       
        boolean swapped = false;

        do {

            swapped = false;

            for (int i = 0; i < array.length - 1; i++) {
                if (array[i] > array[i + 1]) {
                    int temp = array[i];
                    array[i] = array[i + 1];
                    array[i + 1] = temp;
                    swapped = true;
                }
            }
            
        } while (swapped);

        return array;
    }

}
