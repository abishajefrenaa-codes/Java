import java.util.Scanner;
class Currencyconversion {
     public static void main(String[] args) {
        Scanner cur = new Scanner(System.in);
        System.out.println("Enter amount:");
        int amt = cur.nextInt();
        System.out.println("Enter conversion rate:");
        int conrate = cur.nextInt();
        int concurval = amt*conrate ;
        System.out.println("Currency value:Rs" + concurval);
    }
}