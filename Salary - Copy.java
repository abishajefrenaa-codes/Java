import java.util.Scanner;
class Salary {
    public static void main(String[] args) {
        Scanner sal = new Scanner(System.in);
        System.out.println("Enter pay:" );
        int pay = sal.nextInt();
        System.out.println("Enter allowances:");
        int alw = sal.nextInt();
        System.out.println("Enter detection:");
        int det = sal.nextInt();
        int netsalary = pay + alw - det ;
        System.out.println("Estimated net salary:Rs" + netsalary);
        
    }

}