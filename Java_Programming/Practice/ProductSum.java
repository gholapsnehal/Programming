import java.util.Scanner;

public class ProductSum
{
    public static int substractProductSum(int num)
    {
        // input filter
        if(num <= 0)
        {
            return 0;

        }
        
        int digit = 0;
        int sum = 0;
        int product = 1;
        int result = 0;

        while(num > 0)
        {
            digit = num % 10;
            sum = sum + digit;
            product = product * digit;
            num = num / 10;
        }

        result = product - sum;

        return result;

    }
    public static void main(String A[])
    {
        Scanner sc = new Scanner(System.in);

        int iNo = 0, res = 0;

        System.out.println("Enter number : ");
        iNo = sc.nextInt();

        res = substractProductSum(iNo);

        System.out.println("Final Substraction of product and sum of digits is : "+res);

        sc.close();
    }
    
}
