import java.util.ArrayDeque;
public class ValidParentheses {
    public static boolean isValid(String s){
    ArrayDeque<Character> stack=new ArrayDeque<>();
    for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        if(ch=='(' || ch=='{' || ch=='['){
           stack.push(ch);
        }
        else{
            if(stack.isEmpty()){
                return false;
            }
            char top=stack.pop();
            if((ch==')' && top!='(') || (ch=='}' && top!='{') || (ch==']' && top!='[')){
                return false;
            }
        }
    }
        return stack.isEmpty();
}
    public static void main(String[] args){
        String s="[{}]";
        boolean ans=isValid(s);
        System.out.println(ans);
    }
}
