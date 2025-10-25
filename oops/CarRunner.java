class CarRunner{
	public static void main(String[]args){
		Car car1=new Car();
		car1.display();
		
		Car car2=new Car("volvo");
		car2.display();
		
		Car car3=new Car("BMW",200);
		car3.display();
		
		Car car4=new Car(car3);
		car4.display();
		
		Car car5=new Car(new Car("jaguar",250));
		car5.display();
	}
}