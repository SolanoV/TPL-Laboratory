import java.util.Scanner;

public class LabActivity003 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String state = "q0";
        System.out.print("Enter input: ");
        String input = sc.nextLine();

        for(int x = 0; x < input.length(); x++){
            if(state.equals("q0") && input.charAt(x) == '0'  ){
                state = "q1";
            }else if(state.equals("q0") && input.charAt(x)=='1'){
                state = "q0";
            }else if(state.equals("q1") && input.charAt(x)== '0'){
                state = "q1";
            }else if(state.equals("q1") && input.charAt(x)=='1'){
                state = "q2";
            }else if(state.equals("q2") && input.charAt(x)=='0'){
                state = "q1";
            }else if(state.equals("q2") && input.charAt(x)=='1'){
                state = "q0";
            }else{
                System.out.println("Invalid input.. Exiting automaton");
            }

        }
        System.out.println(validateString(state));
        sc.close();
    }
    public static String validateString(String state){
        if(state.equals("q2")){
            return "String accepted";
        }else{
            return "String not accepted";
        }
    }
}//VINZ EULO A. SOLANO
