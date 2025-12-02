public class priklad8 {
    public static void main(String[] args) {
        int[] tazenaCisla = { 1,15,30,2,4,7,5,9,10,12 };
        int[] tipovanaCisla = { 1,9,15,18,4,15,5,10,18,12 };
        int pocetSpravnych = 0;

        for (int i = 0; i < tazenaCisla.length; i++) {
            if (tazenaCisla[i] == tipovanaCisla[i]) {
                System.out.print("\u001B[31m" + tazenaCisla[i] + "\u001B[m" + " ");
                pocetSpravnych++;
            } else {
                System.out.print(tazenaCisla[i] + " ");
            }
        }
        System.out.println();
        System.out.println("Počet uhádnutých čísel je " + pocetSpravnych);


    }}
