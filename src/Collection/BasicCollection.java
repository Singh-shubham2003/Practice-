package Collection;

import java.util.*;

public class BasicCollection {
    public static void main(String[] args){
        List<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(10);
        list.add(10);
        System.out.println(list);

//        list.add(index:);
        System.out.println(list);


        Set<String> list1=new HashSet<>();
        list1.add("10");
        list1.add("hello");
        list1.add("hi there");
        list1.add("there");
        list1.add("there");
        System.out.println(list1);

        // Queue

        Queue<String> list2=new ArrayDeque<>();
        list2.add("hello");
        list2.add("Hi there");
        list2.add("hell");
        System.out.println(list2);

        // Hashmap

        Map<Integer,String> classlist=new HashMap<>();
        classlist.put(1,"raj");
        classlist.put(2,"shubham");
        classlist.put(3,"singh");
        System.out.println(classlist.get(2));
        System.out.println(classlist);


        int number=10;
        Integer num=number;
        int num2=num;
        // autoboxing means converting primitive data into non primitive data type
        System.out.println(num);
        System.out.println(num2);
    }
}
