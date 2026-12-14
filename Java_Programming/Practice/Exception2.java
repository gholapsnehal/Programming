public class Exception2
{
    public static void main(String A[])
    {
    
        try 
        {
        System.out.println("Step 1");
        int result = 10 / 2;
        System.out.println(result);
        System.out.println("Step 2");
        }
        catch (ArithmeticException e) 
        {
            System.out.println("Exception caught");
        }
        finally
        {
            System.out.println("Finally executed");
        }

        System.out.println("Program continues");

    }
    
}
