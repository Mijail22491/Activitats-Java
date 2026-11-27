package arrays;

public class contarNumeroDePositiusArray {
    public static void main(String[] args) {
        
        int[] nums = {-1, 0, 5, -213, 53, -33, 120};

        System.out.println(getPositives(nums));
    }

    public static int getPositives(int[] array) {
        int positives = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] >= 0) {
                positives++;
            }
        }

        return positives;
    }

}
