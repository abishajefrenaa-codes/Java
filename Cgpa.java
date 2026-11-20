import java.util.Scanner;
class Cgpa {
    public static void main(String args[]) {
        Scanner cg = new Scanner(System.in);
        System.out.println("Enter mark1:");
        int a = cg.nextInt();
        System.out.println("Enter mark2:");
        int b = cg.nextInt();
        System.out.println("Enter mark3:");
        int c = cg.nextInt();
        System.out.println("Enter mark 4:");
        int d = cg.nextInt();
        System.out.println("Enter mark5:");
        int e = cg.nextInt();
        System.out.println("Enter mark6:");
        int f = cg.nextInt();
        int totalmarks = a + b + c + d + e + f ;
        double percent = totalmarks / 6.0 ;
        System.out.println("Percentage:" + percent);
        double cgpa = percent / 10 ;
        System.out.println("Overall CGPA of the student:" + cgpa);
    }
}