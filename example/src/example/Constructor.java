package example;

public class Constructor {
	int marks;
	String name;
	Constructor(){
		System.out.println("this is my constructor");
	}

	public static void main(String[] args) {
		Constructor s1 = new Constructor();
		Constructor s2 = new Constructor();

	}

}
