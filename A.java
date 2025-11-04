
public class A
{
	int a;
	void show()
	{
		this.show1();
		System.out.println("This is default constructor");
	}
	void show1()
	{
		int c=500;
		System.out.println(c);
	}
	
	public static void main(String args[])
	{
		A x=new A();
		x.show();
		
		
		
	}
	

}
