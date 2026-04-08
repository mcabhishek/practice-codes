
class A
{
    public void print()
    {
        System.out.println("inside the A clas ");
    }
    static class B
    {
        public void printB(){
            System.out.println("inside the A inner class B");
        }
    }
}
class A_main
{
    public static void main (String args[])
    {
        A a=new A();
        a.print();
        A.B b=new A.B();
        b.printB();
    }
}