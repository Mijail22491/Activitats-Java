package arrays;

public class extendArray {
    
    public static void main(String[] args) {
        
        int[] nums = {9, 2, 6, 4, 1, 0};
        
        arr.printIntArray(extendOfArray(nums));
    }

    public static int[] extendOfArray(int[] array) {

        int min = array[0];
        int max = array[0];

        for (int i = 0; i < array.length; i++) {
            
            if (array[i] > max) {
                max = array[i];
            }
            else if (array[i] < min) {
                min = array[i];
            }

        }

        int[] newArray = {min, max};
        
        return newArray;






    }






}
