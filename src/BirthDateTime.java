import java.util.Scanner;
public class BirthDateTime {
    public static void main(String[] args){
        Scanner in= new Scanner(System.in);
        String year="";
        String month="";
        String day="";
        String minutes="";
        year=SafeInput.getRangedInt(in, "Enter the year you were born",1950,2015);
        month=SafeInput.getRangedInt(in,"Enter the month you were born",1,12);
        day=SafeInput.getRangedInt(in,"Enter the day you were born",1,31);
        minutes=SafeInput.getRangedInt(in,"Enter the time you were born",1,59);
        System.out.println("Your exact date and time of birth is "+ month+ "/" +day+ "/" +year+ " at "+minutes);
    }
}
