class BikeRunner{
	public static void main(String[]args){
	Bike b1	=new Bike();
	b1.display();
	
	Bike b2	=new Bike("pulser ns 200");
	b2.display();
	
	Bike b3=new Bike(" hyabuzza 1200",100);
	b3.display();
	
	Bike b4	=new Bike("Splender 100", 150,45);
	b4.display();
	
	Bike b5=new Bike("Splender 100", 150,45,8000);
	b5.display();
	
	Bike b6	=new Bike("Splender 100", 150,45,6700,900);
	b6.display();
	
	}
}