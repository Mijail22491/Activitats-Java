package arrays;

public class trobarMinimArray {
    public static void main(String[] args) {

        int[] nums = {-1, 0, 5, -213, 53, -33, 120, -6969};
        
        System.out.println(getArrayMin(nums));    
    }

    public static int getArrayMin(int[] array) {
        int min = array[0];
        
        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }

        return min;
    }
}
