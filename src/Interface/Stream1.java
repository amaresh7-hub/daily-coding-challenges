package Interface;
import java.util.*;
public class Stream1 {

	public static void main(String[] args) {
		List<String> employees = Arrays.asList("John","Alexandra","Ben","David","Christina","Amy");
		employees.stream().filter(name->name.length()>=5).sorted().peek(name->name.toUpperCase()).forEach(System.out::println);
		
	}

}
