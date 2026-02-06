import java.util.Scanner;
public class SmartBillingSystem
{
    public static void main (String[] agrs)
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the price of the item: ");
        double price = sc.nextDouble();
        System.out.print("Enter the quantity: ");
        int quantity = sc.nextInt();
        double bill = price * quantity;
        if (bill >= 5000)
        {
            bill = (bill - (0.10 * bill));
        }
        else if (bill >= 2000)
        {
            bill = (bill - (0.05 * bill));
        }
        double finalBill = bill + (0.18 * bill);
        System.out.print(finalBill);
        sc.close();
    }
}