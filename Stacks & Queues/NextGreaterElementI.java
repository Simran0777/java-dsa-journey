import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
public class NextGreaterElementI {
    public static int[] nextGreaterElement(int[]arr1, int[]arr2){
    HashMap<Integer,Integer>nextGreater=new HashMap<>();
    ArrayDeque<Integer> stack=new ArrayDeque<>();
    for(int num:arr2){
        while(!stack.isEmpty() && num>stack.peek()){
            nextGreater.put(stack.pop(),num);
        }
        stack.push(num);
    }
    int[] ans=new int [arr1.length];
    for(int i=0;i<arr1.length;i++){
        ans[i]=nextGreater.getOrDefault(arr1[i],-1);
    }
    return ans;
}
    public static void main(String[] args){
        int [] arr1= {4,1,2};
        int [] arr2= {1,3,2,4};
        int[] ans=nextGreaterElement(arr1,arr2);
        System.out.println(Arrays.toString(ans));
    }
}
