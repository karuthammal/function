package hierarchialinhertance;
class Parent{
	void eat() {
		System.out.println("This is eat");
	}
}
class Child1 extends Parent{
	void smile() {
		System.out.println("This is a smile");
	}
}
class Child2 extends Parent{
	void cry() {
		System.out.println("This is crying");
	}
}

public class Mainclass {

	public static void main(String[] args) {
		Child1 b = new Child1();
		b.eat();
		b.smile();
		Child2 k = new Child2();
		k.eat();
		k.cry();
	}

}
