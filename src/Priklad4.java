public class Priklad4 {
    public static void main(String[] args) {
        long cislo = 5;
        long vysledek = 1;
        for (long i = 1; i<=cislo;i++){

             vysledek*=i;

        }
        if (cislo < 0){
            System.out.println("Nelze dělat faktoriál ze záporného čísla");
        }
        else if (cislo == 0) {
            vysledek = 1;
            System.out.println("Vysledek je " + vysledek);
        }
        else {
            System.out.println("Vysledek je " + vysledek);
        }


    }
}
