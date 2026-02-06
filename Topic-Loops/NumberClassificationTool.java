import java.util.Scanner;
public class NumberClassificationTool
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        if (num > 0)
        {
            System.out.println("positive");
        }
        else if (num < 0)
        {
            System.out.println("negative");
        }
        else
        {
            System.out.println("Zero");
        }
        if (num % 2 == 0)
        {
            System.out.println("Even");
        }
        else
        {
            System.out.println("Odd");
        }
        if (num % 5 == 0 && num % 7 == 0)
        {
            System.out.println("True");
        }
        else
        {
            System.out.println("False");
        }
        sc.close();
    }
}