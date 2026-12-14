public class Exception3
{
    public static void main(String A[])
        {
            String str = null;

            try
            {
                int num = Integer.parseInt(str);
                System.out.println("Number : "+num);
                
            }
            catch(NumberFormatException e)
            {
                System.out.println("Invalid number format");
            }
            finally
            {
                System.out.println("Finally block executed");
            }

        }
    
}
