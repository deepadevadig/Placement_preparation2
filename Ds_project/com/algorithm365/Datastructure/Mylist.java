package com.algorithm365.Datastructure;
import java.util.ArrayList; // Built in packages

public class Mylist {
    
    private ArrayList<Integer> list = new ArrayList();

    public void addElement(int element)
    {
        list.add(element);
    }
    public void PrintList()
    {
        System.out.println("List =" + list);
    }
}
