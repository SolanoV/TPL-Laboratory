import java.util.Scanner;

public class LabActivity002 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter sentence: ");
        String sentence=sc.nextLine().toLowerCase();
        System.out.print("Enter letter: ");
        char letter=sc.next().charAt(0);
        System.out.println(charCount(sentence,letter));

    }

    public static String charCount(String sentence, char letter) {
        /*
        This method counts the number of occurrences of the user-input character in the input sentence.
         */
        int count=0;
        for(int i=0;i<sentence.length();i++){
            if(sentence.charAt(i)==letter){
                count++;
            }
        }
        return "The letter \'"+letter+"\' occured "+count+" time/s.";
    }
}//VINZ EULO A. SOLANO
