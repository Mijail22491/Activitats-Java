package funcions;

public class bocata {
    public static void main(String[] args) {
        
        String bocata = "Bocata";
        menjar(bocata);
    }

    public static String mossegar(String s) {
        int mida = 1 + (int) (Math.random()*4);
        return s.substring(0, mida);
    }

    public static boolean esTragable(String s) {
        return s.length() <= 4;
    }

    public static void tragar(String b) {
        System.out.println(b);
        System.out.println("Nom!");
    }

    public static String llevar(String b, String t) {
        return b.replaceFirst(t, "");
    }

    public static void menjar(String sandwich) {
        if (esTragable(sandwich)) {
            tragar(sandwich);
        }
        else {
            String boci = mossegar(sandwich);
            String resta = llevar(sandwich, boci);
            menjar(boci);
            menjar(resta);
        }
    }

}
