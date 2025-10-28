import java.util.Scanner;
public class Reggie {
    public static void main(String[] args) {
        String SSN_Pattern = "\\d{3}-\\d{2}-\\d{4}";
        Scanner in = new Scanner(System.in);
        System.out.println("Enter an SSN");
        String input = in.nextLine();
        String M_Pattern = "(M|m)\\d{5}$";
        String Menu_Choice = "[OoSsVvQq]$";


        if (input.matches(SSN_Pattern)) {
            System.out.println("This is a valid SSN");
        } else {
            System.out.println("This is not a valid SSN");
        }
        if (input.matches(M_Pattern)){
            System.out.println("This is a valid UC student M number");
        }else {
            System.out.println("This is not a valid UC student M number");
        }
        if (input.matches(Menu_Choice)){
            System.out.println("This is a valid menu choice");
        }else {
            System.out.println("This is not a valid menu choice");
        }
    }
}
