import java.util.Scanner;
public class CheckOut {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        double itemPrice=0;
        double items=0;
        double totalPrice=itemPrice*items;

        itemPrice=SafeInput.getRangedDouble(in,"Enter the price of the item",.50,10);
        items=SafeInput.getRangedDouble(in,"Enter the number of items",1,10);
        System.out.printf("The total cost of the items are "+ totalPrice);

    }
}
