package Interface;

interface Car1 {
	int speed();
}

public class LambdaExpression {

	public static void main(String[] args) {
		Car1 c = () -> 50;
		System.out.print(c.speed());
}
}
