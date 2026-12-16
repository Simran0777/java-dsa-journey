import java.util.HashMap;
public class frequency{
public static void checkFrequency(int[]arr){
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        System.out.println(map);
    }
    public static void main(String[] args){
        int[] arr={1,2,1,1,2,3,3,4,3};
        checkFrequency(arr);
    }
}