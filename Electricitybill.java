import java.util.Scanner;
class Electricitybill {
    public static void main(String[] args) {
        Scanner ele = new Scanner(System.in);
        System.out.println("Enter number of units consumed:");
        int units = ele.nextInt();
        System.out.println("Enter cost per unit:");
        int cost = ele.nextInt();
        int totalamount = units * cost ;
        System.out.println("Total bill amount=" + totalamount);
    }
}