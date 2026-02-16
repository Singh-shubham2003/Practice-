package Array;

public class LeftRotate {
    public static void main(String[] args) {
        int []a={10,20,30,40};
        int temp=a[0];
        for(int i=0;i<a.length-1;i++){
            a[i]=a[i+1];
        }
        a[a.length-1]=temp;
        for(int x:a){
            System.out.println(x  );
        }
    }
}
