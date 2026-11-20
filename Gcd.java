import java.util.Scanner;
public class Gcd {
    static int gcd(int a,int b){
        if(b==0){
            return a;
        }
        return gcd(b,a%b);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number1:");
        int a = sc.nextInt();
        System.out.println("Enter number2:");
        int b = sc.nextInt();
        int result = gcd(a,b);
        System.out.println(result);
     }
}
