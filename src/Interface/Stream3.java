package Interface;


import java.util.Arrays;
import java.util.Comparator;
import java.util.Set;

public class Stream3 {

	public static void main(String[] args) {
		String[] fruits = {"Apple", "Banana", "Avocado", "Mango", "Apricot"};

		Set<String> favoriteFruits = Set.of("Mango", "Papaya", "Avocado");
		Arrays.stream(fruits)
		.filter(favoriteFruits::contains)
		.sorted(Comparator.reverseOrder())
		.forEach(System.out::println);
	}

}
