 import java.util.Scanner;
 class Primeorcomposite {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter number:");
        int num = obj.nextInt();
        int count = 0;
        for(int i=1;i<=num;i++){
            if(num%i==0){
                count = count + 1;
            }
        }
        if(count==2){
            System.out.println("Prime");
        }
        else{
            System.out.println("Composite");
        }
    }
 }
