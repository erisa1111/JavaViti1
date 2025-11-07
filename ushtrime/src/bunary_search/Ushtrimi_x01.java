package bunary_search;
//Liang - Faqe 988 - Listing 25.5 - TestBST.java

/* Te krijohet nje Binary Search Tree duke e perdore klasen BST.
* Te shtohen ne tree: George, Michael, Tom, Adam, Jones, Peter, Daniel.
* Te shfaqet tree inorder.
* Te shfaqet tree postorder.
* Te shfaqet tree preorder.
* Te kontrollohet madhesia e pikave (nodes) ne tree.
* Te kontrollohet nese Peter eshte ne tree
* Te gjendet shtegu deri te Peter.  
* Klasa BST eshte ne Liang - Faqe 983 - Listing 25.4 - BST.java
* Tree.java eshte ne Faqe 980 - Listing 25.3
*/

public class Ushtrimi_x01 {
	public static void main(String[] args) {
		// Create a BST
		BST<String> tree = new BST<>();
		tree.insert("George");
		tree.insert("Michael");
		tree.insert("Tom");
		tree.insert("Adam");
		tree.insert("Jones");
		tree.insert("Peter");
		tree.insert("Daniel");

		// Traverse tree
		System.out.print("Inorder (sorted): ");
		tree.inorder();
		System.out.print("\nPostorder: ");
		tree.postorder();
		System.out.print("\nPreorder: ");
		tree.preorder();
		System.out.print("\nThe number of nodes is " + tree.getSize());

		// Search for an element
		System.out.print("\nIs Peter in the tree? " + tree.search("Peter"));

		// Get a path from the root to Peter
		System.out.print("\nA path from the root to Peter is: ");
		java.util.ArrayList<BST.TreeNode<String>> path = tree.path("Peter");
		for (int i = 0; path != null && i < path.size(); i++)
			System.out.print(path.get(i).element + " ");
	}

}
