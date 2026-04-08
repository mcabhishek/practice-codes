@FunctionalInterface
interface A
{
	void show();
}
class B implements A
{
	public void show()
	{
		System.out.println("inside the B show");
	}
}
class functional_inteface
{
	public static void main(String args[])
	{
		A obj=new B();
		obj.show();
	}
}