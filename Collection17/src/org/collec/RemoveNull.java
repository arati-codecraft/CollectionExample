package org.collec;
import java.util.*;
public class RemoveNull {

	public static void main(String[] args) 
	{
		ArrayList <Integer> al=new ArrayList<>();
        
		al.add(10);
		al.add(null);
		al.add(20);
		al.add(40);
		al.add(null);
		
		System.out.println("Array before removing null"+al);
		
		al.removeAll(Collections.singleton(null));
		System.out.println("Array after removing null"+al);
		
	}

}
