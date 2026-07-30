import java.util.*;
public class ArmstrongNumber
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number: ");
        int num = sc.nextInt();
        int n = num;
        int count = Digits(n);
        int d = 0;
        int sum = 0;
        while(n != 0)
        {
            d = n % 10;
            sum += (int) Math.pow(d,count);
            n /= 10;
        }
        if(num == sum)
        {
            System.out.println(num + " is an Armstrong Number");
        }
        else
        {
            System.out.println(num + " is not an Armstrong Number");
        }
    }

    public static int Digits(int a)
    {
        if(a == 0)
            {
                return 1;
            }
        int c = 0;
        while(a != 0)
        {
            c++;
            a /= 10;

        }
        return c;
    }
}