import java.util.Scanner;
class FibonacciSeries
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n value: ");
        int n = sc.nextInt();
        int first = 0;
        int second = 1;
        System.out.print("0, 1");
        for(int i=0; i<n-2; i++)
        {
            int next = first + second;
            System.out.print(", "+ next);
            first = second;
            second = next;
        }
    }
}