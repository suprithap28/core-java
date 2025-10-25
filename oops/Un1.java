class Un1{
	public static void main(String []args){
		int x=100,y=110,z=120,a=10,b=20,c=30;
		int result1=x-- + --x;
		int result2=x++ - ++y + z++ - --a + b-- - --c;
		int result3=++x + y++ - ++z + a-- - --b + c--;
		int result4=x-- + --y + z++ + a++ + ++b + c++;
		System.out.println(result1);
		System.out.println(result2);
		System.out.println(result3);
		System.out.println(result4);
		System.out.println(x);
		System.out.println(y);
		System.out.println(z);
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
	
		}
}