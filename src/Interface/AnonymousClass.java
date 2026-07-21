package Interface;

public class AnonymousClass {

	public static void main(String[] args) {
		Car c = new Car() {
			public void drive() {
				System.out.println("Anonymous Class Called ");
			}
		};
		c.drive();
		Car c1 = new Car() {
			public void drive() {
				System.out.println("Anonymous Class2 Called");
			}
			
			public int ride() {
				return 200;
			}
		};
		c1.drive();
		int a = c1.ride();
		System.out.println(a);

	}

}
