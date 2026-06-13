
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        while(true){
            System.out.print("$ ");

            Scanner sc = new Scanner(System.in);
            String input = sc.nextLine();

            if(input.equals("exit")) {
                break;
            }
            else if(input.startsWith("echo ")) {
                System.out.println(input.substring(5));
            }
            else if(input.startsWith("type ")) {
                String command = input.substring(5);
                if(command.equals("echo") || command.equals("type") || command.equals("exit")) {
                    System.out.println(command +" is a shell builtin");
                }
                else {
                    System.out.println(command + ": not found");
                }
            }
            else {
                System.out.println(input + ": command not found");
            }
        }

    }
}
