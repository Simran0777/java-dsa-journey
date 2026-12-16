import java.util.HashMap;
public class Twosum{
public static void twoSum(int[]arr,int target){
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int needed=target-arr[i];
            if(map.containsKey(needed)){
                System.out.println(i+","+map.get(needed));
                break;
            }
        map.put(arr[i],i); }
    }
    public static void main(String[] args){
        int[] arr={1,6,4,8,6};
        int target=9;
        twoSum(arr,target);
    }
}