package ushtrime1;
import java.util.*;


public class maj {
	/*public int binary(int[] a, int x) {
		if(a[a.length/2]==x) {
			return x;
		}
	     else if (a[a.length/2]<x) {
	    	 //int mid = a.length/2;
	    	 int []b;
	    	 for (int i=0; i<a.length; i++) {
	    		 b[i]=a[i];
	    	 }
			
		}*/
		
	//}
	public static int jumpSearch(int[] arr, int x) {
		int n = arr.length;
		int step =(int)Math.floor(Math.sqrt(n));
		int prev =0;
		while(arr[Math.min(step, n)-1]<x) {
			prev = step;
			step +=(int)Math.floor(Math.sqrt(n));
			if (prev >= n) {
				return -1;
			}
			while(arr[prev]<x) {
				prev++;
				if (prev ==Math.min(step, n))
					return -1;
			}
			if(arr[prev]==x) {
				//return prev;
				return -1;
			}
		}
		return prev;
	}
	
	   /* public static void printUniqueCharactersInRomanNumerals(Map<String, String> romanet) {
	        Set<Character> uniqueCharacters = new HashSet<>();

	        for (String romanNumeral : romanet.values()) {
	            for (char c : romanNumeral.toCharArray()) {
	                uniqueCharacters.add(c);
	            }
	        }

	        System.out.println("Unique characters in each Roman numeral:");

	        for (Map.Entry<String, String> entry : romanet.entrySet()) {
	            String name = entry.getKey();
	            String romanNumeral = entry.getValue();

	            Set<Character> uniqueCharactersInNumeral = new HashSet<>();

	            for (char c : romanNumeral.toCharArray()) {
	                uniqueCharactersInNumeral.add(c);
	            }

	            System.out.println(name + ": " + uniqueCharactersInNumeral);
	        }
	    }*/

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*Sets store a group of nonduplicate elements.
          Lists store an ordered collection of elements.
          Stacks store objects that are processed in a last-in, first-out fashion.
          Queues store objects that are processed in a first-in, first-out fashion.
          PriorityQueues store objects that are processed in the order of their priorities.*/
		ArrayList<String> lista= new ArrayList<>();
		ArrayList<String> lista2= new ArrayList<>();
		
		lista.add("Prishtina");
		lista.add("Prizreni");
		lista.add("Peja");
		lista.add("Podujeva");
		System.out.println("a list of cities in lista: "+ lista);
		System.out.println(lista.remove("Prishtina"));
		
		lista2.add("Kosova");
		lista2.add("Shqiperia");
		lista2.add("Mali i Zi");
		lista2.add("Maqedonia");
		
		System.out.println("a list of countries in lista2: "+ lista2);
		System.out.println(lista2.addAll(lista));
		
		System.out.println(lista);
		System.out.println(lista2);
		// addAll, retainAll, remove, removeAll, kthejn rezultat bulean
		System.out.println(lista2.contains("Prishtina"));
		/*
		 * +add(e: E): boolean
         +addAll(c: Collection<? extends E>): boolean
         +clear(): void
         +contains(o: Object): boolean
         +containsAll(c: Collection<?>): boolean
         +equals(o: Object): boolean
         +isEmpty(): boolean
         +remove(o: Object): boolean
         +removeAll(c: Collection<?>): boolean
         +retainAll(c: Collection<?>): boolean
         +size(): int
         +toArray(): Object[]
         +toArray(a: T[]): T[]*/
		//The List interface extends the Collection interface and defines a collection for 
		//storing elements in a sequential order
		lista2.get(0);
		System.out.println(lista2.get(0));
		/*+add(index: int, element: E): void
         +addAll(index: int, c: Collection<? extends E>) 
         : boolean
         +get(index: int): E
         +indexOf(element: Object): int
         +lastIndexOf(element: Object): int
         +listIterator(): ListIterator<E>
         +listIterator(startIndex: int): ListIterator<E>
         +remove(index: int)
         : E
         +subList(fromIndex: int, toIndex: int)
         : List<E>
         +set(index: int, element: E): E*/
		LinkedList<Object> obj1= new LinkedList<Object>(lista);
		obj1.addFirst("red");
		obj1.add("erisa");
		obj1.addLast("last");
		obj1.addFirst("this is first");
		System.out.println(obj1);
		//lower(e),   floor(e),            ceiling(e), and         higher(e)
		//less than,  less than or equal,  greater than or equal,  and greater
		/*The pollFirst() and pollLast() methods remove and return the first and last 
          element in the tree set, respectively.*/
		Set<String> set = new HashSet<>();
		// Add strings to the set
		set.add("London");
		set.add("Paris");
		set.add("New York");
		set.add("San Francisco");
		set.add("Beijing");
		set.add("New York");
		
		TreeSet<String> treeSet = new TreeSet<>(set);
		System.out.println("Sorted tree set: " + treeSet);
		
		// Use the methods in SortedSet interface
		System.out.println("first(): " + treeSet.first());
		System.out.println("last(): " + treeSet.last());
		System.out.println("headSet(\"New York\"): " +
		treeSet.headSet("New York"));
		System.out.println("tailSet(\"New York\"): " +
		treeSet.tailSet("New York"));
		
		// Use the methods in NavigableSet interface
		System.out.println("lower(\"P\"): " + treeSet.lower("P"));
		System.out.println("higher(\"P\"): " + treeSet.higher("P"));
		System.out.println("floor(\"P\"): " + treeSet.floor("P"));
		System.out.println("ceiling(\"P\"): " + treeSet.ceiling("P"));
		System.out.println("pollFirst(): " + treeSet.pollFirst());
		System.out.println("pollLast(): " + treeSet.pollLast());
		System.out.println("New tree set: " + treeSet);
		//maps
		Map<String, Integer> hashMap = new HashMap<>();
		 hashMap.put("Smith", 30);
		 hashMap.put("Andersen", 31);
		 hashMap.put("Lewis", 29);
		 hashMap.put("cook", 29);
		 hashMap.put("Smith", 50);
		 System.out.println("the hashmap : "+hashMap);
		 Map<String, Integer> hashMap1 = new HashMap<>();
		 hashMap1.putAll(hashMap);
		 
		 Map<String, Integer> treeMap = new TreeMap<>(hashMap);
		 System.out.println(treeMap);
		 
		/* Map<String, Integer> linked = new LinkedHashMap<>(16 , 0.75f, true);
		 linked.put("smith", 30);
		 linked.put("erisa", 33);
		 linked.put("smith123", 20);*/
		 // pytje qe bjen ne provim , linkedhash, hashmap, treemap,treeset
		 
		/* Map<String, String> map = new LinkedHashMap<>();
		 map.put("123", "John Smith");
		 map.put("111", "George Smith");
		 map.put("123", "Steve Yao");
		 map.put("222", "Steve Yao");
		 System.out.println("(1) " + map);
		 System.out.println("(2) " + new TreeMap<String, String>(map));
		 map.forEach((k, v) −> {
		 if (k.equals("123")) System.out.println(v);});*/
		 // output
		 /*(1) {123=Steve Yao, 111=George Smith, 222=Steve Yao}
             (2) {111=George Smith, 123=Steve Yao, 222=Steve Yao}
            Steve Yao*/
		 Map<Integer, Integer> pas = new HashMap<>();
		 pas.put(12, 2);
		 pas.put(2, 3);
		 pas.put(7, 4);
		 pas.put(12, 5);
		 System.out.println(pas);
		 System.out.println(" ");
		 System.out.println(pas.get(12));
		 pas.remove(12);
		 System.out.println(pas);
		 for(Integer val:pas.values()) {
			 System.out.println(val);
			 
		 }
		 
		 
		/* Map<String, String> romanet = new HashMap<>();
		 romanet.put("Andrea", "Romani1");
		 romanet.put("Richard", "Romani1");
		 romanet.put("Jackie", "Romani1");
		 romanet.put("Owen", "Romani1");
		 romanet.put("Jenneta", "Romani1");
		 romanet.put("Bob", "Romani2");
		 romanet.put("Paul", "Romani2");
		 romanet.put("Andrea", "Romani2");
		 romanet.put("Jack", "Romani2");
		 romanet.put("Owen", "Romani2");
		 romanet.put("Silvia", "Romani2");
		 printUniqueCharactersInRomanNumerals(romanet);*/
		 
		 
		 //zgjidhe ne shpi:
		/* ArrayList <Character> arr= new ArrayList<>();
		 arr.add('a');
		 arr.add('b');
		 arr.add('a');
		 arr.add('A');
		 arr.add('c');
		 arr.add('D');
		 arr.add('C');
		 arr.add('c');
		 arr.add('a');
		 System.out.println(arr);
		 for (int i=0; i<arr.size() ; i++) {
			 Map<Character, Integer> map = new HashMap<>();
			 Set<Character> set1 = new HashSet<>();
			 int times=0;*/
		 //kur fshihet rrenja ne nje trung, elementi me i madh/djathte i deges se majte vendoset ne rrenje te re. 
		 
		 int[] a = {1,2,3,4,5,6,7,8,9,10};
		 int x=2;
		 
		 for(int i =0; i<a.length; i++) {
			 if (a[a.length/2] < x) {
				 
				
			 }
			 else {
				 
			 }
		 }
		 int arr[]= {1,2,3,4,5,6,7,8,9};
		 //int x=2;
		 int n= arr.length;
		 
			 
	}		 
}

	
