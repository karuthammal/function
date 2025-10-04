package example;
class Para{
	int age;
	String name;
	Para(int a, String b){
		age = 20;
		name = "karuthu";
	}
	void display() {
		System.out.println(age+" "+name);
	}
}

public class Tvs {

	public static void main(String[] args) {
		Para s1 = new Para(20,"karuthu");
		s1.display();

	}

}
