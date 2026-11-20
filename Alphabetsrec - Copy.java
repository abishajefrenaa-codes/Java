import java.util.Scanner;
public class Alphabetsrec {
    static void alpha(char ch){
        if(ch < 'a'){
            return;
        }
        System.out.println(ch);
        alpha((char)(ch-1));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter alphabet");
        char ch = sc.next().charAt(0);
        alpha(ch);

    }
}

