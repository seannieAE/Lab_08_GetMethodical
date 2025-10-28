import java.util.Scanner;
public class DevTest {
    public static String getNonZeroLenString( Scanner pipe, String prompt){
        String retString ="";
        do {
            retString=pipe.nextLine();
            System.out.println("\n"+prompt + ":");
        }while (retString.length()==0);
        return retString;

    }
    public static String getInt(Scanner pipe, String prompt){
        String retString ="";
        do {
            retString= pipe.nextLine();
            System.out.println("\n"+prompt + ":");
        }while (retString.length()==0);
        return retString;
    }
    public static String getDouble(Scanner pipe, String prompt){
        String retString ="";
        do {
            retString= pipe.nextLine();
            System.out.println("\n"+prompt + ":");
        }while (retString.length()==0);
        return retString;
    }
    public static String getRangedInt(Scanner pipe, String prompt, int low, int high){
        String reString ="";
        do {
            reString= pipe.nextLine();
            System.out.println("\n"+prompt + ":");
        }while (reString.length()==0);
        return reString;
    }
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high){
        double result =0;
        boolean done = false;
        do {
            System.out.println("\n"+prompt + ":");
            if (pipe.hasNextDouble()){
                result= pipe.nextDouble();
                pipe.nextLine();
                if (result >= low && result <= high){
                    done=true;
                }
                else {
                    System.out.println("the number must be between "+low+" and "+high);
                }
            }else {
                System.out.println("Sorry, enter a number");
                pipe.nextLine();
            }
        }while (!done);
        return result;
    }
    public static boolean getYNConfirm(Scanner pipe, String prompt){
        boolean result=true;
        boolean done=false;
        String Y="";
        String N="";
        do{
            result=pipe.nextBoolean();
            System.out.println("\n"+prompt + ":");
            done=true;
        }while(!done);
        return result;
    }


}
