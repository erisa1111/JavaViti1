package ushtrime1;
import java.util.*;

public class ntest2 {

	public static void main(String[] args) {
		TreeSet<String> set=new TreeSet<String>();
		set.add("ABC");
		set.add("ABfbh");
		set.add("CB");
		set.add("BAC");
		set.add("erisa");
		set.add("meli");
		set.add("melisa");
		//set.trim
		//System.out.println(set.headSet("meli"));
		System.out.println(set.tailSet("meli"));
       // set.pollFirst();
       // set.pollLast();
		System.out.println(set);
		Stack<String> st= new Stack<String>();
		System.out.println(st.size());
		//st.push(null);
		//st.pop();
		st.push("micheal");
		st.push("susan");
		st.push("tom");
		System.out.println("size of the stack before trimming"+ st.size());
		st.trimToSize();
		System.out.println("the stacs size after trimming:" +st.size());
		System.out.println(st);
		System.out.println(st.pop());
		System.out.println(st);
		Queue<String> qu= new LinkedList<>();
		//LinkedList<String> qu= new LinkedList<>();
		//ArrayList<String> qu= new ArrayList<>();
		qu.add("erisa");
		qu.add("flamur");
		qu.add("florian");
		System.out.println(qu.remove("flrian"));
		qu.remove();
		System.out.println(qu);
		
		/*MyArrayList<Double> list = new MyArrayList<>();
		list.add(1.5);
		list.trimToSize();
		list.add(3.4);
		list.add(17.2);
		list.add(7.2);*/
		LinkedList<String> l=new LinkedList<String>();
		l.add("A");
		l.add("B");
		l.add("C");
		l.add("E");
		l.add(2,"D");
		l.add("F");
		l.add("G");
		System.out.println(l);
		l.remove("D");
		l.remove(3);
		System.out.println(l);
		l.set(2, "Z");
		System.out.println(l.get(4));
		System.out.println(l);
		l.addFirst("erisa");
		l.addLast("nita");
		System.out.println(l);
		int[] vargu = new int[10];
		System.out.println(vargu.length);
		vargu[0]=1;
		//vargu.trimToSize();
		
		

	}

}
