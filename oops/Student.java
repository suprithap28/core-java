class Student{
	String name;
	static String college;
	public static void main(String[]args){
		System.out.println(Student.college);
		Student student=new Student();
		Student student1=new Student();
		System.out.println(student.college);
		Student.college="ABC college";
		System.out.println(Student.college);
		System.out.println(student.college);
		student.name="Rudresh";
		System.out.println(student.name);
		System.out.println(student1.name);
	}
}
		