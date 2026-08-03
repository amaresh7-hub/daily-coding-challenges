package Interface;

import java.util.stream.IntStream;

public class Stream5 {
	public static void main(String[] args) {
		//IntStream.of(10,13,1341,134,12,5,26,62).filter(t->t%2==0).forEach(System.out::println);
		//IntStream.range(1, 11).filter(n->n%5==0).forEach(System.out::println);
		IntStream.iterate(1,n->n+1).filter(n->n%2==0).filter(n->n%5==0).limit(10).forEach(System.out::println);
	}
}
