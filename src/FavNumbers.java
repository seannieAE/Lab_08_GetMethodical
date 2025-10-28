import java.util.Scanner;
public class FavNumbers {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        String FavInteger= "";
        String FavDouble="";
        FavInteger= SafeInput.getInt(in, "Enter your favorite integer");
        FavDouble= SafeInput.getDouble(in,"Enter your favorite double");
        System.out.println("Your favorite numbers are "+ FavInteger + "&" + FavDouble);
    }
}
