
public class SuperClass {
	public static void main(String[] args) {
		new B();
	}
}

class A {
	A() {
		show();
	}

	void show() {
		System.out.print("A");
	}
}

class B extends A {
	int x = 10;

	@Override
	void show() {
		System.out.print(x);
	}
}
