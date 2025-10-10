import java.util.ArrayList;
import java.util.Scanner;

public class LabActivity004 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Source Language: ");
        String str = sc.nextLine();
        sc.close();
        System.out.print("Output is: ");
        ArrayList<String> lexemes = lexemeSplit(str);

        for (String lexeme : lexemes) {
            if (!lexeme.isEmpty()) {
                System.out.print(tokenizer(lexeme)+" ");
                //System.out.print(" " + lexeme + "\n");//for debugging
            }
        }
    }

    public static String tokenizer(String lexeme){
        if(lexeme.matches("int|double|char|String")){
            return "<data_type>";
        }
        else if(lexeme.equals("=")){
            return "<assignment_operator>";
        }
        else if(lexeme.equals(";")){
            return "<delimiter>";
        }
        else if(lexeme.matches("\".*\"|'[^']'|[-+]?\\d*\\.?\\d+([eE][-+]?\\d+)?")){
            return "<value>";
        }
        else if(lexeme.matches("[a-zA-Z_][a-zA-Z0-9_]*")){
            return "<identifier>";
        }
        return "<error>";
    }

    public static ArrayList<String> lexemeSplit(String input) {
        /*Splits the input string accordingly.
        Made this because it errors out when it comes String values*/
        ArrayList<String> lexemes = new ArrayList<>();
        StringBuilder currentLexeme = new StringBuilder();
        boolean inString = false;
        char stringDelimiter = '"';

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (inString) {
                currentLexeme.append(c);
                if (c == stringDelimiter) {
                    inString = false;
                    lexemes.add(currentLexeme.toString().trim());
                    currentLexeme.setLength(0);
                }
            } else {
                if (c == '"' || c == '\'') {
                    if (currentLexeme.length() > 0) {
                        lexemes.add(currentLexeme.toString().trim());
                        currentLexeme.setLength(0);
                    }
                    inString = true;
                    stringDelimiter = c;
                    currentLexeme.append(c);
                } else if (c == '=' || c == ';') {
                    if (currentLexeme.length() > 0) {
                        lexemes.add(currentLexeme.toString().trim());
                        currentLexeme.setLength(0);
                    }
                    lexemes.add(String.valueOf(c));
                } else if (Character.isWhitespace(c)) {
                    if (currentLexeme.length() > 0) {
                        lexemes.add(currentLexeme.toString().trim());
                        currentLexeme.setLength(0);
                    }
                } else {
                    currentLexeme.append(c);
                }
            }
        }

        if (currentLexeme.length() > 0) {
            lexemes.add(currentLexeme.toString().trim());
        }
        return lexemes;
    }
}//VINZ EULO A. SOLANO
