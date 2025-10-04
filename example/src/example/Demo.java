package example;
class ZXYW{
	int num1;
	int num2;
	int result;
	ZXYW(int a,int b){
		num1 = a;
		num2 = b;
	}
	void display() {
		result = num1 + num2;
		System.out.println("Result = "+result);
	}
}

public class Demo {

	public static void main(String[] args) {
		ZXYW obj = new ZXYW(10,20);
		obj.display();
		

	}
}



