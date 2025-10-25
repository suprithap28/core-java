public class MemoryExample{
	public static int staticVariable=10;
	public String instanceVariable="hello";
	public void mymethod(int parameter){
		int localVariable=20;
		String newString= new String("World");
		System.out.println(staticVariable+""+instanceVariable+""+localVariable+""+parameter+""+newString);
	}
	public static void main(String[]args){
		MemoryExample obj=new MemoryExample();
		obj.mymethod(20);
	}
}
