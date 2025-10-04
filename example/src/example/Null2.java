package example;
class ASDF{
	
	String name;
	int age;
	
	ASDF(String a,int b){
		name = a;
		age = b;
		
	}
	void display() {
		
		System.out.println(name + " " + age);
	}
}

public class Null2 {

	public static void main(String[] args) {
		ASDF obj = new ASDF(null, 0);
		obj.display();
		

	}
}

