// throw - throws difference
// exception

import java.util.Scanner;

public class Exception4 
{
    public static void checkAge(int age) throws ArithmeticException
    {
        if(age < 18)
        {
            throw new ArithmeticException("Not eligible for vote");
        }

        System.out.println("eligible to vote");

    }
    public static void main(String A[]) 
    {
        Scanner sc = new Scanner(System.in);

        int Age = 0;

        System.out.println("Enter your age : ");
        Age = sc.nextInt();

        try
        {
            checkAge(Age);
        }
        catch(ArithmeticException e)
        {
            System.out.println(e.getMessage());
        }   
        
        sc.close();
    }    
}
