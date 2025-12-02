public class Priklad6 {
    public static void main(String[] args) {
        int pocetHodu = 100;
        int kostka1 = (int) (Math.random()*6 )+1;
        int kostka2 = (int) (Math.random()*6 )+1;
        int kostka3 = (int) (Math.random()*6 )+1;

       while(pocetHodu!=0){


           if (kostka1 == kostka2 && kostka2 == kostka3){
               System.out.println( "\u001B[31m" + kostka1 + " " + kostka2 + " " + kostka3 + "\u001B[0m");

           }
           else {
               System.out.println(kostka1 + " " + kostka2 + " " + kostka3);
              ;
           }
           pocetHodu--;
           kostka1 = (int) (Math.random()*6 )+1;
           kostka2 = (int) (Math.random()*6 )+1;
           kostka3 = (int) (Math.random()*6 )+1;
       }
    }
}
