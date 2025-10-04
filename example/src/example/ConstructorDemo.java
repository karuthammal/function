package example;
class ABCD{
	int num1;
	int num2;
	int result;
	ABCD(){
		num1 = 10;
		num2 = 20;
	}
	void display() {
		result = num1 + num2;
		System.out.println("Result = "+result);
	}
}

public class ConstructorDemo {

	public static void main(String[] args) {
		ABCD obj = new ABCD();
		obj.display();
		

	}

}
