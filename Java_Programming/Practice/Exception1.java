import java.util.*;

public class Exception1
{
    public static void main(String A[])
    {
        Scanner sc = new Scanner(System.in);

        int iNo1 = 0, iNo2 = 0;

        System.out.println("Enter first Number : ");
        iNo1 = sc.nextInt();

        System.out.println("Enter second Number : ");
        iNo2 = sc.nextInt();

        try
        {
            int result = iNo1/iNo2;
            System.out.println(result);
        }

        catch(ArithmeticException eobj)
        {
            System.out.println("Cannot divide by zero");
        }
        finally
        {
            System.out.println("Finally block executed");
        }

        System.out.println("Program continues");
       
    }


  
}
