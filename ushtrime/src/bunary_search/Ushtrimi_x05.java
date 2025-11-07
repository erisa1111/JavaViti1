package bunary_search;
//Liang - Faqe 1000 - 25.5.5

/* Te krijohet nje Binary Search Tree duke e perdore klasen BST.
* Te shtohen ne tree: George, Michael, Tom, Adam, Jones, Peter, Daniel.
* Te shfaqet Max dhe Min elementi ne tree.
*/

public class Ushtrimi_x05 {

	public static void main(String[] args) {
		BST<String> tree = new BST<>();
		tree.insert("George");
		tree.insert("Michael");
		tree.insert("Tom");
		tree.insert("Adam");
		tree.insert("Jones");
		tree.insert("Peter");
		tree.insert("Daniel");

		System.out.println("Max elememt in the tree is " + java.util.Collections.max(tree)
				+ " and the min elememt in the tree is " + java.util.Collections.min(tree));
	}
}
