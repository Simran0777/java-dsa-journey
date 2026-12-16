import java.util.HashSet;
public class longestSequence{
public static void longestSequence(int[]arr){
        HashSet<Integer> set=new HashSet<>();
        int longest=0;
        for(int i=0;i<arr.length;i++){
            set.add(arr[i]);
        }
        for(int num: set){
            if(!set.contains(num-1)){
            int curr=num;
            int count=1;
               while(set.contains(curr+1)){
                count++;
                curr++;
            } 
            
                longest=Math.max(longest,count);
            }
    }
    
            System.out.println(longest);}
    public static void main(String[] args){
        int[] arr={100,4,200,1,2,3};
        longestSequence(arr);
    }
}