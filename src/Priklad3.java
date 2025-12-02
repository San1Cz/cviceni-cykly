public class Priklad3 {
    public static void main(String[] args) {
        int random = (int) (Math.random()*6 )+1;
       while(random!=6){
           System.out.println(random);
           random = (int) (Math.random()*6 )+1;

       }

    }
}
