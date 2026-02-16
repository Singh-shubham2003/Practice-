package Stack;

public class Main {
    static int MAX=5;
    static int[] stack=new int [MAX];
    static int top=-1;

    static void push(int val){
        if(top==MAX-1){
            System.out.println("stack overflow");
        }
        else{
            stack[++top]=val;
            System.out.println(val+"");
        }
    }
}
