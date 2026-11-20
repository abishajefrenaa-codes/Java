import java.util.Scanner;
public class Occurenc{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input the string
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        // Input the character to search
        System.out.print("Enter the character to find: ");
        char ch = sc.next().charAt(0);

        int count = 0;

        // Count occurrences
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ch) {
                count++;
            }
        }

        // Display result
        System.out.println("The character '" + ch + "' occurs " + count + " time(s).");

        sc.close();
    }
}
