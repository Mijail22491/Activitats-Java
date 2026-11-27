package arrays;

public class trobarMaximArray {
    public static void main(String[] args) {

        int[] nums = {-1, 0, 5, -213, 53, -33, 120};
        
        System.out.println(getArrayMax(nums));    
    }

    public static int getArrayMax(int[] array) {
        int max = array[0];
        
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }

        return max;
    }
}
