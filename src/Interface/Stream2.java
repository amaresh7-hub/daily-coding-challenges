package Interface;

import java.util.Comparator;
import java.util.List;

public class Stream2 {

	public static void main(String[] args) {
//		String sentence = "Our channel provides Amazing Automation content for Java "
//				+ "and Selenium learners and professionals";
//		Arrays.stream(sentence.split("\\s"))
//		.filter(word -> Character.toLowerCase(word.charAt(0))=='a')
//		.map(word -> word.toLowerCase())
//		.map(word -> {
//			StringBuilder sb = new StringBuilder();
//			return sb.append(word).reverse().toString();
//		})
//		.sorted(Comparator.comparingInt(word->word.length()))
//		.forEach(word->System.out.println(word+" "+word.length()));
//		String a = "Amaresh";
//		String b = "Vijay";
		//Comparator<String> len = (a,b) -> Integer.compare(a.length(),b.length());
		// Ascending order by length
		//Comparator<String> byLength = (s1,s2) -> Integer.compare(s1.length(), s2.length());
		List<String> words = List.of("automation", "and", "java");

		// Define comparator
		Comparator<String> byLength = (s1, s2) -> Integer.compare(s1.length(), s2.length());

		// Use inside stream pipeline
		words.stream()
		     .sorted(byLength)
		     .forEach(System.out::println); 
		// Output: and, java, automation
		
	}

}
