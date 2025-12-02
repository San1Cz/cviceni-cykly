public class Priklad2 {
    public static void main(String[] args) {
        int cisla[] = {1,0,0,0,1,4,5,7,8,9,4,5,7,8,1,2,3,0,0,0};
        int pocet = 0;
        for (int i : cisla){
            if (i == 0 ){
                pocet++;
            }

        }
        System.out.println("Pocet nul v seznamu je " + pocet);
    }
}
