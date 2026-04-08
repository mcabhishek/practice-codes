
abstract class A
{
    abstract public void print();
}
class abstaract_anonymous_class
{
    public static void main (String args[])
    {
        A a=new A()
        {
            public void print()
            {
                System.out.println("inside the new method ");
            }
        };
        a.print();
    }
}

