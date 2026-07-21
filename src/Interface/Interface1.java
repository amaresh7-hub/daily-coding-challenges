package Interface;

@FunctionalInterface
interface Car{
	void drive();
	default int ride() {
		return 10;
	}
}
class BMW implements Car{
	@Override
	public void drive() {
		System.out.println("BMW Drive Method Called");
	}
	public int ride() {
		return 50;
	}
}

public class Interface1 {

	public static void main(String[] args) {
		BMW bmw = new BMW();
		bmw.drive();
		int a = bmw.ride();
		System.out.print(a);
	}

}
