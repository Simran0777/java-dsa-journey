import java.util.ArrayDeque;
public class MyQueue {
    ArrayDeque<Integer> s1=new ArrayDeque<>();
    ArrayDeque<Integer> s2=new ArrayDeque<>();
    public void push(int x){
        s1.push(x);
    }
    public int pop(){
        peek();
        return s2.pop();
    }
    public int peek(){
        if(s2.isEmpty()){
            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }
        }
        return s2.peek();
    }
    public boolean empty(){ 
        return s1.isEmpty() && s2.isEmpty(); 
    }
 public static void main(String[] args){
    MyQueue q = new MyQueue();
    q.push(1);
    q.push(2);
    System.out.println(q.peek());
    System.out.println(q.pop());   
    System.out.println(q.empty());     
    }
}
