import java.util.HashSet;
public class Intersection{
    public static void findCommon(int[]arr1, int[]arr2){
        HashSet<Integer> first=new HashSet<>();
        HashSet<Integer> second=new HashSet<>();
        for(int i=0;i<arr1.length;i++){
        first.add(arr1[i]); }
        for(int i=0;i<arr2.length;i++){
        if(first.contains(arr2[i])){
            second.add(arr2[i]);
        } }
        int[] ans=new int [second.size()];
        int idx=0;
        for(int num:second){
            ans[idx++]=num;
            System.out.println(num);
        }
        }

        public static void main(String[] args){
        int [] arr1={1,2,4,5,3,7,8};
        int [] arr2={1,2,3,6,9,8};
        findCommon(arr1,arr2);
       
    }
}