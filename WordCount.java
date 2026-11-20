import java.util.Scanner;

public class WordCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        String words[] = new String[100];
        int count[] = new int[100];
        int n = 0;
        String word = "";

        // Extract words manually
        for (int i = 0; i <= sentence.length(); i++) {
            if (i == sentence.length() || sentence.charAt(i) == ' ') {
                if (word.length() > 0) {
                    int found = 0;

                    // Check if word already exists
                    for (int j = 0; j < n; j++) {
                        if (words[j].equals(word)) {
                            count[j]++;
                            found = 1;
                            break;
                        }
                    }

                    // If new word, add it
                    if (found == 0) {
                        words[n] = word;
                        count[n] = 1;
                        n++;
                    }

                    word = "";
                }
            } else {
                word = word + sentence.charAt(i);
            }
        }

        System.out.println("Word Occurrences:");
        for (int i = 0; i < n; i++) {
            System.out.println(words[i] + " : " + count[i]);
        }

        sc.close();
    }
}
