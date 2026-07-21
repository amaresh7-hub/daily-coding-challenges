package Interface;


import java.util.Arrays;
import java.util.List;

public class MethodReference1 {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Sujatha","Ram","Hari","Amaresh","Sitaram");
		ForEachMethod fem = new ForEachMethod();
		
		names.forEach(fem::Greet);
	}
//	public static void Greet(String s) {
//		StringBuilder sb = new StringBuilder();
//		sb = sb.append(s);
//		System.out.println(sb);
//	}
		

}
