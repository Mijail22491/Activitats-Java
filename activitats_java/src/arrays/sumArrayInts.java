package arrays;

public class sumArrayInts {
    public static void main(String[] args) {
        
        int[] nums = {22, 3, 7, 11}; 
        
        System.out.println(sumArray(nums));
        System.out.println(getArrayAverage(nums));

    }

    public static int sumArray(int[] array) {
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            sum += array[i];
        }
        
        return sum;
    }

    public static float getArrayAverage(int[] array) {
        return (float)sumArray(array)/array.length;
    }
}
