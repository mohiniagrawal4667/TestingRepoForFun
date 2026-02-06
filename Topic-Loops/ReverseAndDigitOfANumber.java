import java.util.Scanner;
public class ReverseAndDigitOfANumber
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int rev = 0;
        int temp = num;
        while (temp > 0)
        {
            rev = rev * 10 + temp % 10;
            temp /= 10;
        }
        temp = num;
        int sum = 0;
        while (temp > 0)
        {
            sum += temp % 10;
            temp /= 10;
        }
        temp = num;
        int digits = 0;
        while (temp > 0)
        {
            digits++;
            temp /= 10;
        }
        System.out.println("After reversing the number we get "+rev);
        System.out.println("Sum of the digits of the given number is "+sum);
        System.out.println("Total number of digits in the given number is "+digits);
        sc.close();
    }
}