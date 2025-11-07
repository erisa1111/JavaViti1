package Sets_Maps;
//Liang - Faqe 844 - Listing 21.5 - TestTreeSetWithComparator

/* Te krijohet nje TreeSet krahasuese Set<GeometricObject> set = new TreeSet<>(new GeometricObjectComparator());
* Te shtohen ne bashkesi nje derjtkendes me diagonale (4, 5). dy rrath me rreze (40), nje drejtkendesh me diagonale (4, 1) dhe nje rreth me rreze (20)
* Te shfaqen elementet nga TreeSet (Syprina e Siperfaqes)
* GeometryObject eshte ne Listing 13.1
* GeometricObjectComparator eshte ne Listing 20.5
* Rectangle eshte ne Listing 11.3
* Circle eshte ne Listing 11.2  */

import java.util.*;

public class ushtrimi_05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Create a tree set for geometric objects using a comparator
		Set<GeometricObject> set = new TreeSet<>(new GeometricObjectComparator());
		set.add(new Rectangle(4, 5));
		set.add(new Circle(40));
		set.add(new Circle(40));
		set.add(new Rectangle(4, 1));
		set.add(new Circle(20));

		// Display geometric objects in the tree set
		System.out.println("A sorted set of geometric objects");
		for (GeometricObject element : set)
			System.out.println("area = " + element.getArea());

	}

}
