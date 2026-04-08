import java.util.Scanner;
class abhiException extends RuntimeException
{
    public abhiException(String str)
    {
        super(str);
    }
}
class Exception_handling3
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int i=sc.nextInt();
        int j;
        try{
            j=10/i;
            throw new abhiException("i am not sure");
        }
        catch(abhiException e)
        {
            j=10/1;
            System.out.println("the value of j is"+j);
            System.out.println("inside the abhiException the value is define as"+e);
        }
        // catch(Exception e)
        // {
        //     j=10/2;
        //     System.out.println("the value of j is"+j);
        //     System.out.println("inside the default the value is define as"+j);
        // }
        finally
        {
             System.out.println("the value of j is");
            System.out.println("inside the end block");
        } 
    }
}