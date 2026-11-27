package funcions;

public class invertString {
    public static void main(String[] args) {
        System.out.println(invert("Hola"));
    }

    public static String invert(String s) {
        if (s.length() == 1) {
            return s;
        }

        char fc = s.charAt(0);
        String s2 = s.substring(1, s.length());
        return invert(s2) + fc;
    }
}
