class Mobile
{
    String model;
    String specs;
    static String name;
    public void show()
    {
        System.out.println("model :"+model+"specs :"+specs+"name :"+name);
    }

    static{
        name="i phone";
        System.out.println("inside static block");
    }
}
class static_block
{
    public static void main(String args[]) throws ClassNotFoundException
    {
        Mobile mob=new Mobile();
        mob.model="15 Series";
        mob.specs="a14 bionic";
 
        
        Mobile mob2=new Mobile();
        mob2.model="i pad 10";
        mob2.specs="a 16 bionic";

        
        Class.forName("Mobile");

        mob.show();
        mob2.show();
    }
}

