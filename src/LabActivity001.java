import java.util.Scanner;

public class LabActivity001 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a word/phrase: ");
        String word = sc.nextLine();
        System.out.println(palindromeCheck(word));
        sc.close();

    }
    public static String palindromeCheck(String word) {
        /*
        This 'method' returns a String "word is a palindrome" if the word/phrase is a palindrome,
        it returns "word is NOT a palindrome", otherwise.
         */
        String cleanedWord = word.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String reverseWord = "";
        for(int i = cleanedWord.length(); i>0; i--) {
            reverseWord+=cleanedWord.charAt(i-1);
        }
        return cleanedWord.equals(reverseWord)?word+" is a palindrome":word+" is NOT a palindrome";
    }
}//VINZ EULO A. SOLANO



