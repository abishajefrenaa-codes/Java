import java.util.Scanner;
class Sumnaturalnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        System.out.println("Enter required range to add:");
        int r = sc.nextInt();
        for(int i=1;i<r;i++){
            sum = sum + i ;
            System.out.println(sum);
        }
    }
}
