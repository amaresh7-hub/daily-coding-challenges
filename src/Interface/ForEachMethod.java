package Interface;
import java.util.*;

public class ForEachMethod {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10,20,30,40);
		list.forEach(i-> System.out.print(i+" "));
		System.out.println();
		list.forEach(System.out::println);

	}
	public  void Greet(String s) {
		StringBuilder sb = new StringBuilder();
		System.out.println(sb.append(s));
	}

}
