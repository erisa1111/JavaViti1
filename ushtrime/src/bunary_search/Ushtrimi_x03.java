package bunary_search;

//Liang - Faqe 992 - Listing 25.7 - TestBSTDelete.java

/* Te krijohet nje Binary Search Tree duke e perdore klasen BST.
* Te shtohen ne tree: George, Michael, Tom, Adam, Jones, Peter, Daniel.
* Te krijohet public static void printTree(BST tree) per printim te Tree (inorder, postorder, preorder dhe madhesia e nyjeve (Nodes)
* Te shfaqet tree inorder, postorder, preorder dhe madhesia e nyjeve (Nodes), permes deklarimit te mesiperm.
* Te largohet George nga tree.
* Te shfaqet tree inorder, postorder, preorder dhe madhesia e nyjeve (Nodes), permes deklarimit te mesiperm.
* Te largohet Adam nga tree.
* Te shfaqet tree inorder, postorder, preorder dhe madhesia e nyjeve (Nodes), permes deklarimit te mesiperm.
* Te largohet Michael nga tree.
* Te shfaqet tree inorder, postorder, preorder dhe madhesia e nyjeve (Nodes), permes deklarimit te mesiperm.
*/

public class Ushtrimi_x03 {
	public static void main(String[] args) {
		BST<String> tree = new BST<>();
		tree.insert("George");
		tree.insert("Michael");
		tree.insert("Tom");
		tree.insert("Adam");
		tree.insert("Jones");
		tree.insert("Peter");
		tree.insert("Daniel");
		printTree(tree);

		/*System.out.println("\nAfter delete George:");
		tree.delete("George");
		printTree(tree);*/

		System.out.println("\nAfter delete Adam:");
		tree.delete("Adam");
		printTree(tree);

		System.out.println("\nAfter delete Michael:");
		tree.delete("Michael");
		printTree(tree);
	}

	public static void printTree(BST tree) {
		// Traverse tree
		System.out.print("Inorder (sorted): ");
		tree.inorder();
		System.out.print("\nPostorder: ");
		tree.postorder();
		System.out.print("\nPreorder: ");
		tree.preorder();
		System.out.print("\nThe number of nodes is " + tree.getSize());
		System.out.println();
	}

}
