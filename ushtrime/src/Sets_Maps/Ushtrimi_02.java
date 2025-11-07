package Sets_Maps;

public class Ushtrimi_02 {
	// Liang - Faqe 840 - Listing 21.2 - TestMethodsInCollection

	/*
	 * Te krijohet nje bashkesi e tipit string. Te shthen stringjet (add): San
	 * Francisco, Beijing, New York, London, Paris Te shfaqet "Bashkesia 1 eshte: "
	 * + bashkesia 1 Te shfaqet madhesia e bashkesise 1 Te largohet stringu "London"
	 * nga bashkesia 1 Te shfaqet pas perditesimit "Bashkesia 1 eshte: " + bashkesia
	 * 1 Te shfaqet madhesia e bashkesise 1 se perditesuar Te krijohet nje bashkesi
	 * tjeter e tipit string. Te shthen stringjet (add): Shanghai, London, Paris Te
	 * shfaqet "Bashkesia 2 eshte: " + bashkesia 2 Te shfaqet madhesia e bashkesise
	 * 2 Te kontrollohet nese taipet eshte ne bashkesine 2 Te shtohen te gjitha
	 * elementet e bashkesise 2 ne bashkesine 1 Te shfaqen elementet e bashkesise 1
	 * te perditesuar Te largohen te gjitha elementet e bashkesise 2 nga bashkesia 1
	 * Te shfaqen elementet e bashkesise 1 te perditesuar Te nxjerren dhe te shfaqen
	 * elementet e perbashketa te bashkesise 1 te mbetur dhe bashkesise 2
	 */

	// TODO Auto-generated method stub
	public static void main(String[] args) {
		// Create set1
		java.util.Set<String> set1 = new java.util.HashSet<>();

		// Add strings to set1
		set1.add("London");
		set1.add("Paris");
		set1.add("New York");
		set1.add("San Francisco");
		set1.add("Beijing");

		System.out.println("Bashkesia 1 eshte: " + set1);
		System.out.println(set1.size() + " elemente ne bashkesine 1");

		// Delete a string from set1
		set1.remove("London");
		System.out.println("\nBashkesia 1 eshte: " + set1);
		System.out.println(set1.size() + " elemente ne bashkesine 1");

		// Create set2
		java.util.Set<String> set2 = new java.util.HashSet<>();

		// Add strings to set2
		set2.add("London");
		set2.add("Shanghai");
		set2.add("Paris");
		System.out.println("\nBashkesia 2 eshte: " + set2);
		System.out.println(set2.size() + " elemente ne bashkesine 2");

		System.out.println("\nA eshte Taipei ne bashkesine 2? " + set2.contains("Taipei"));

		set1.addAll(set2);
		System.out.println("\nPasi bashkesia 2 eshte shtuar ne bashkesine 1, atehere bashkesia 1 eshte: " + set1);

		set1.removeAll(set2);
		System.out.println("Pasi bashkesia 2 eshte larguar ne bashkesine 1, atehere bashkesia 1 eshte: " + set1);

		set1.retainAll(set2);
		System.out.println("Pas nxjerrjes se elementeve te perbashketa te bashkesise 1 dhe 2: " + set1);

	}

}
