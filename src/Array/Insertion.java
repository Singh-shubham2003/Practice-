package Array;

public class Insertion {
    public static void main(String[] args) {
        int[] a = new int[5];
        a[0]=10; a[1]=20; a[2]=30;
        int pos=1, ele=15;
        for(int i=3;i>pos;i--) a[i]=a[i-1];
        a[pos]=ele;
        for(int i=0;i<4;i++) System.out.println(a[i]);


    }
}
