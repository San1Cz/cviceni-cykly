public class Priklad7 {
    public static void main(String[] args) {
        int cisla[] = {1,5,7,12,0,1,4,7,2,5,8,98,7,5,45,78,45};
        int nejvetsi = cisla[0];
        for (int i = 1; i < cisla.length; i++) {
            if (nejvetsi <=cisla[i]){
                nejvetsi = cisla[i];
            }
        }
        System.out.println("Nejvetsi cislo z cyklu je " + nejvetsi);
    }
}
