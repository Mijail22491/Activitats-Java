package funcions;

public class adivinarNumeroEntre0y100 {
    
    static int top = 100;
    static int bottom = 0;
    static int average = (bottom + top) / 2;
    public static void main(String[] args) {
        guessRecursive(80);
    }

    public static int guess(int num) {

        int bottom = 0;
        int top = 100;
        
        int average = (bottom + top) / 2;

        int iterations = 0;

        while (average != num) {
            iterations++;
            
            if (num < average) {
                top = average;
            }
            else if (num > average) {
                bottom = average;
            }
            average = (bottom + top) / 2;
        }
        return average;
    }

    public static void guessRecursive(int num) { // 80
        if (num == average) {
            System.out.println(average);
        }
        else {
            if (num < average) {
                top = average;
            }
            else if (num > average) {
                bottom = average;
            }
            average = (bottom + top) / 2;
            guessRecursive(num);
        }

    }
}
