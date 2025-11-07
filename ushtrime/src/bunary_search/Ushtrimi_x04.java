package bunary_search;

//Liang - Faqe 999 - Listing 25.10 - TestBSTWithOterator.java

/* Te krijohet nje Binary Search Tree duke e perdore klasen BST.
* Te shtohen ne tree: George, Michael, Tom, Adam, Jones, Peter, Daniel.
* te shfaqet tree me shkronja te medha me Iterator.
*/

public class Ushtrimi_x04 {
	public static void main(String[] args) {
		BST<String> tree = new BST<>();
		tree.insert("George");
		tree.insert("Michael");
		tree.insert("Tom");
		tree.insert("Adam");
		tree.insert("Jones");
		tree.insert("Peter");
		tree.insert("Daniel");

		for (String s : tree)
			System.out.print(s.toUpperCase() + " ");
	}

}
