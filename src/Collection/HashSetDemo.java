package Collection;

import java.util.*;

public class HashSetDemo {
    public static void main(String[] args) {
//        HashSet<Integer> h=new HashSet<>();
//        h.add(10);
//        h.add(10);
//        h.add(5);
//        System.out.println(h);

        //TreeSet
//        TreeSet<Integer> t=new TreeSet<>();
//        t.add(3);
//        t.add(1);
//        t.add(2);
//        System.out.println(t);

        // queue
//        PriorityQueue<Integer> q=new PriorityQueue<>();
//        q.add(30);
//        q.add(10);
//        q.add(20);
//        System.out.println(q);

        // HashMap
        HashMap<Integer,String> m=new HashMap<>();
        m.put(1,"Java");
        m.put(2,"DS");

        // Iterate inside map
        for(Map.Entry<Integer,String> e:m.entrySet()){
            System.out.println(e.getKey()+" "+e.getValue());
        }
        System.out.println(m);
        System.out.println(m.get(1));
    }
}
