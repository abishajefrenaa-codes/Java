import java.util.Scanner;
class Bankdetails {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter choice:");
        int choice = obj.nextInt();
        int deposit = 0;
        int bal = 0;
        switch(choice){
            case 1->{
                System.out.println("Enter amount to deposit:");
                deposit = obj.nextInt();
                System.out.println("Successfully deposited: Rs" + deposit);
            }
            case 2->{
                
                System.out.println("Balance amount is Rs");
            }
            case 3->{
                System.out.println("Enter amount to withdraw:");
                int withdraw = obj.nextInt();
                if(withdraw<=bal){
                    System.out.println("Successfully withdrawn :Rs" + withdraw);
                }
                else{
                    System.out.println("Insufficient balance");
                }
             }
        }
    } 
}   
