package tresenratlla;

import java.util.Arrays;
import java.util.Scanner;

/* Millores:

M3 -> Els jugadors poden elegir el seu nom.
M5+ -> Cada jugador pot triar el seu propi caràcter per jugar.
M8 -> Els jugadors poden indicar la dimensió del tauler i numero de jugadors qualsevol. 

Millores Extra:
Estadístiques que mostren el jugador que ha guanyat (Sino, mostrara empat), com ha guanyat i el número total de tirades entre tots el jugadors.

*/

public class TresEnRatlla {
    
    public static char[][] tauler;

    public enum RESULTAT {EN_JOC, GUANYADOR_F, GUANYADOR_C, GUANYADOR_DD, GUANYADOR_DA, EMPAT};
    public static RESULTAT resultat;

    public static int torn = 0;
    public static int[] ordreTorns = {};
    public static int numTirades;

    public static int dimensio;

    public static String[] jugadors = {};
    public static char[] simbolsJugadors = {};

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        configurarPartida(input); // Confirgurar la partida abans de començar
        inicialitzaPartida();
        mostrarTauler(tauler);
        while(!partidaAcabada()){
            ferTirada(input, torn, tauler);
            mostrarTauler(tauler);
            resultat = comprovaResultat(tauler);
            torn = canviarTorn(torn); 
        }
        mostrarResultat(resultat);
    }

    public static void configurarPartida(Scanner scanner) {
        do {
            dimensio = demanar("Introdueix la dimensió del tauler: ", scanner);
        } while (dimensio < 1);

        int numJugadors;

        do {
            System.out.println("Quants jugadors hi ha?: ");
            numJugadors = scanner.nextInt();
        } while (numJugadors < 1);

        afegirJugadors(numJugadors, scanner);
        
    }

    public static boolean tornGeneratDuplicat(int r, int[] o) {
        for (int i = 0; i < o.length; i++) {
            if (o[i] == r) {
                return true;
            }
        }
        return false;
    }

    public static void afegirJugadors(int numJugadors, Scanner scanner) {
        String[] arrayJugadors = new String[numJugadors];
        char[] arraySimbolsJugadors = new char[numJugadors];
        for (int i = 0; i < numJugadors; i++) {
            System.out.println("Nom del jugador: " + (i+1) + "?: ");
            String nomJugador = scanner.next();
            arrayJugadors[i] = nomJugador;

            char simbolJugador = '\u0000';
            
            do {
                System.out.println("Símbol del jugador " + (i+1) + "[" + nomJugador + "]?:");
                simbolJugador = scanner.next().charAt(0);
            } while(simbolRepetit(simbolJugador, arraySimbolsJugadors));

            arraySimbolsJugadors[i] = simbolJugador;
        }
        jugadors = arrayJugadors;
        simbolsJugadors = arraySimbolsJugadors;
    }

    public static boolean simbolRepetit(char simbol, char[] array) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == simbol) {
                return true;
            }
        }
        return false;
    }

    public static void inicialitzaPartida(){
        tauler = new char[dimensio][dimensio];
        for(int i=0; i<tauler.length; i++){
            for(int j=0; j<tauler[0].length; j++){
                tauler[i][j] = ' ';
            }
        }
        resultat = RESULTAT.EN_JOC;
        torn = 0;
        numTirades = 0;
    }

    public static void mostrarTauler(char[][] t){
        for(int i=0; i<t.length; i++){
            for(int j=0; j<t[0].length; j++){
                
                System.out.print("|");
                System.out.print(t[i][j]);

                if(j == t[0].length-1){
                    System.out.print("|");
                }
            }
            System.out.println();
        }
    }

    public static boolean partidaAcabada(){
        return (numTirades == tauler.length * tauler.length ||
                resultat != RESULTAT.EN_JOC);
    }

    public static void ferTirada(Scanner input, int torn, char[][] t){
        int f, c;
        System.out.println("JUGADOR " + (torn+1) + "(" + simbolsJugadors[torn] + "): " + jugadors[torn]);
        do {
            f = demanar("Indica la fila: ", input);
            c = demanar("Indica la Columna: ", input);
        } while(!tiradaValida(f, c, tauler));

        tauler[f][c] = simbolsJugadors[torn];
        numTirades++;
    }

    public static int demanar(String missatge, Scanner input){
        System.out.print(missatge);
        return input.nextInt();
    }

    public static boolean tiradaValida(int f, int c, char[][] t){
        return (f>=0 && f<t.length &&
                c>=0 && c<t.length &&
                t[f][c] == ' ');
    }

    public static RESULTAT comprovaResultat(char[][] t){

        boolean guanyaF = false;
        for(int f=0; f<t.length; f++) {
            boolean b = true;
            for(int c=0; c<t.length-1; c++) {
                b = b && (t[f][c] == t[f][c+1] &&
                          t[f][c] != ' ');
            }
            guanyaF = b || guanyaF;
        }


        boolean guanyaC = false;
        for(int c=0; c<t.length; c++) {
            boolean b = true;
            for(int f=0; f<t.length-1; f++){
                b = b && (t[f][c] == t[f+1][c] &&
                          t[f][c] != ' ');
            }
            guanyaC = b || guanyaC;
        }

        boolean bDD = true;
        for(int i=0; i<t.length; i++){
            bDD = bDD && (t[i][i] == t[0][0] && t[i][i] != ' ');
        }
        boolean guanyaDD = bDD;


        boolean bDA = true;
        for(int c=0, f = t.length-1; c<t.length; c++, f--){
            bDA = bDA && (t[f][c]==t[f][c] && t[f][c] != ' '); // errada indexOutOfBounds
        }
        boolean guanyaDA = bDA;

        if(guanyaF) {
            return RESULTAT.GUANYADOR_F;
        }
        else if (guanyaC) {
            return RESULTAT.GUANYADOR_C;
        }
        else if (guanyaDD) {
            return RESULTAT.GUANYADOR_DD;
        }
        else if (guanyaDA) {
            return RESULTAT.GUANYADOR_DA;
        }

        else if(numTirades == tauler.length * tauler.length){
            return RESULTAT.EMPAT;
        }
        else {
            return RESULTAT.EN_JOC;
        }
    }

    public static int canviarTorn(int torn){
        if (resultat != RESULTAT.EN_JOC) {
            return torn;    
        }
        
        if (torn >= jugadors.length - 1) {
            return 0;
        }
        
        return torn + 1;
    }

    public static void mostrarResultat(RESULTAT r){
        if(r == RESULTAT.EMPAT){
            System.out.println("La partida acaba en EMPAT.");
        }
        else if(r != RESULTAT.EN_JOC){
            System.out.println("El guanyador de la partida és " + jugadors[torn] + "!\n");
        }

        System.out.println("---------Estadistiques---------");
        System.out.println("Guanyador: " + jugadors[torn]);
        
        System.out.print("Forma de guanyar: ");
        switch (r) {
            case RESULTAT.GUANYADOR_F: System.out.print("Fila"); break;
            case RESULTAT.GUANYADOR_C: System.out.print("Columna"); break;
            case RESULTAT.GUANYADOR_DD: System.out.print("Diagonal Descendent"); break;
            case RESULTAT.GUANYADOR_DA: System.out.print("Diagonal Ascendent"); break;
            default: System.out.print(" - "); break;
        }

        System.out.print("\nJugadors: ");
        printStringArray(jugadors);
        System.out.println("\nNumero de tirades totals: " + numTirades);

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
}

