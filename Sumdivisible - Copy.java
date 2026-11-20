import java.util.Scanner;
class Sumdivisible {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int num = sc.nextInt();
        int total = 0;
        for(int i=1;i<=num;i++){
            if(i%3==0 && i%5==0){
                total = total + i;
            }
        }
        System.out.println(total);
    }
}
