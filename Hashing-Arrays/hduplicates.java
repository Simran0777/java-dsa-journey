import java.util.HashMap;
public class hduplicates{
public static void duplicates(int[]arr){
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                System.out.println("contain duplicates");
                return;
            }
        map.put(arr[i],1); }
    }
    public static void main(String[] args){
        int[] arr={1,6,4,8,6};
        duplicates(arr);
    }
}