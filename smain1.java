
interface A1
{
    void print1();
    void print2();
}
class B1 implements A1
{
    public void print1()
    {
        System.out.println("the print1");
    }
    public void print2()
    {
        System.out.println("the print1");
    }
}
class interface_problem()
{
    public static void main(String args[])
    {
        A1 a=new B1();
        a.print1();
        a.print2();
    }
}