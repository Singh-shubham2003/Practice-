package BInaryTree;

import java.util.*;

    public class SortComp implements Comparable<SortComp>{
        int id;
        SortComp(int id){
            this.id=id;
        }
        public int compareTo(SortComp s){
            return id-s.id;
        }
        public String toString(){return id+"";}
        public static void main(String[] args){
            ArrayList<SortComp> l=new ArrayList<>();
            l.add(new SortComp(3));
            l.add(new SortComp(1));
            Collections.sort(l);
            System.out.println(l);
        }
    }

