package ushtrime1;
import java.util.*;

public class listat {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> list= new ArrayList<>();
		List<String> list2= new ArrayList<>();
        list.add("bllaa");
        list.add("blla22a");
        list.add("bllaa333");
        list.add("bllaa11");
        list.add("bllaa555");
        list.add("bllaa");
        //String [] arr = list.toArray();
        list.add("erisa");
        System.out.println(list.equals(list2));
       System.out.println(list.lastIndexOf("bllaa"));
        System.out.println(list.get(0));
        System.out.println(list);
        
	}

}
