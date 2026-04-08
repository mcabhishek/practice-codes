package P2;
class OtherPackage
{
	OtherPackage()
	{
		P1.Protection P=new P1.Protection();
        System.out.println("inside Protection");
        System.out.println("my name is :"+P.name);
        //System.out.println("my age is :"+P.age);
        //System.out.println("my adress is :"+P.Address);
        //System.out.println("my hobby is :"+P.Hobby);

	}
}