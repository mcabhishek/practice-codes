class para
{ 
    public void paragraph()
    { System.out.println("para ");}
}
class para1 extends para
{ 
    public void paragraph()
    { System.out.println("para 1");}
}
class method_overidding
{
    public static void main(String args[])
    {
        para1 pa=new para1();
        pa.paragraph();
    }
}
