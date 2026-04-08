
abstract class  A
{
    public abstract void A_print();
    public void print(){System.out.println("inside the A print");}
}
abstract class B extends A
{
    public abstract void B_print();
    public void A_print(){System.out.println("inside the B print but defined bt A");}
}
class C extends B
{
     public  void B_print(){System.out.println("inside c but declaredf in B");}
}
class Main
{
    public static void main(String args[])
    {
        A a=new C();
        a.print();
        a.A_print();
        a.B_print();
    }
}

