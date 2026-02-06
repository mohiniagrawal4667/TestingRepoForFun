import java.util.Scanner;
public class EmployeeSalaryCalculator
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter your salary: ");
        int salary = sc.nextInt();
        int net = salary;
        if (salary >= 30000)
        {
            net += ((0.2 * salary) + (0.15 * salary));
        }
        else
        {
            net += ((0.1 * salary) + (0.08 * salary));
        }
        net -= (0.12 * salary);
        System.out.print(net);
        sc.close();;
    }
}