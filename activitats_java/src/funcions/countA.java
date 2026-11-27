package funcions;

public class countA {
    public static void main(String[] args) {
        
        System.out.println(getARecursive("Ahola"));

    }

    public static int getA(String s) { // abeja
        int a = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'a' || s.charAt(i) == 'A') {
                a++;
            }

        }
        return a;
    }

    public static int getARecursive(String s) { // abeja
        
        int a = 0;

        if (s.length() == 1 && s.charAt(0) == 'a' || s.charAt(0) == 'A') {
            return 1;
        }
        else {
            a++;
        }
        
        getARecursive(s.substring(s.charAt(1)));
        return a;

    }
}
