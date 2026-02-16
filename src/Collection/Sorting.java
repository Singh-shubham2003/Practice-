package Collection;

import java.util.Arrays;
class Student {
    int id;
    String name;

    Student(int id,String name){
        this.id=id;
        this.name=name;
    }
}
public class Sorting {
    public static void main(String[] args){
//        int [] arr={1,5,3,7,9,11};
//        Arrays.sort(arr);
//        System.out.println(Arrays.toString(arr));
//        System.out.println(Arrays.stream(arr).sum());

        // sorting of object without using inbuilt functions

        Student[] arr=new Student[3];
        arr[0]=new Student(3,"Shubham");
        arr[1]=new Student(1,"ram");
        arr[2]=new Student(2,"Harsh");

        for(int i=0;i< arr.length-1;i++){
            for(int j=0;j< arr.length-1-i;j++){
                if(arr[j].id >arr[j+1].id){
                    Student temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }

        for(int i=0;i< arr.length;i++){
            System.out.println(arr[i].id +" " + arr[i].name);
        }
    }
}
