package bunary_search;

//Liang - Faqe 988 - Listing 25.5 - TestBST.java

/* Te krijohet nje array e tipit integer me elementet: 2, 4, 3, 1, 8, 5, 6, 7
* Te krijohet nje Binary Search Tree duke e perdore klasen BST me elementet nga array e krijuar
* Te shfaqet tree inorder.
* Te shfaqet tree postorder.
* Te shfaqet tree preorder.
* Te kontrollohet madhesia e pikave (nodes) ne tree.
* Te kontrollohet nese 9 eshte ne tree
* Te shtohet 9 ne tree.  
* Te kontrollohet nese 9 eshte ne tree
* Te shfaqet tree inorder.
* Te shfaqet tree postorder.
* Te shfaqet tree preorder.
* Te kontrollohet madhesia e pikave (nodes) ne tree.
* Te shfaqet shtegu deri tek 9.
*/
public class Ushtrimi_x02 {
	public static void main(String[] args) {
		Integer[] numbers = { 2, 4, 3, 1, 8, 5, 6, 7 };
		BST<Integer> intTree = new BST<>(numbers);
		System.out.print("Inorder (sorted): ");
		intTree.inorder();
		System.out.print("\nPostorder: ");
		intTree.postorder();
		System.out.print("\nPreorder: ");
		intTree.preorder();
		System.out.print("\nThe number of nodes is " + intTree.getSize());

		System.out.print("\nIs 9 in the tree? " + intTree.search(9));
		intTree.insert(9);
		System.out.print("\nIs 9 in the tree? " + intTree.search(9));
		System.out.print("\nInorder (sorted): ");
		intTree.inorder();
		System.out.print("\nPostorder: ");
		intTree.postorder();
		System.out.print("\nPreorder: ");
		intTree.preorder();
		System.out.print("\nThe number of nodes is " + intTree.getSize());
		System.out.print("\nA path from the root to 9 is: ");
		java.util.ArrayList<BST.TreeNode<Integer>> path = intTree.path(9);
		for (int i = 0; path != null && i < path.size(); i++)
			System.out.print(path.get(i).element + " ");
	}

}
