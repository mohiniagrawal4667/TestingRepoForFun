import java.util.Scanner;
public class MenuDrivenCalculator
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter first number: ");
        double first = sc.nextInt();
        System.out.print("Enter second number: ");
        double second = sc.nextInt();
        System.out.println("1. Addition\n2. Subtraction\n3. Multiplication\n4. Division\n5. Modulus");
        System.out.print("Enter your choice (1,2,3,4,5): ");
        int choice = sc.nextInt();
        switch (choice)
        {
            case 1:
                System.out.print(first + second);
                break;
            case 2:
                System.out.print(first - second);
                break;
            case 3:
                System.out.print(first * second);
                break;
            case 4:
                if (second == 0)
                {
                    System.out.print("Zero is not allowed");
                }
                else
                {
                    System.out.print(first / second);
                }
                break;
            case 5:
                if (second == 0)
                    {
                        System.out.print("Zero is not allowed");
                    }
                    else
                    {
                        System.out.print(first % second);
                    }
                    break;
            default:
                System.out.print("Please enter a valid choice");
        }
        sc.close();
    }
}