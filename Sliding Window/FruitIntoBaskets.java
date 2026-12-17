import java.util.HashMap;
public class FruitIntoBaskets{
public static int fruitIntoBaskets(int[] arr){
HashMap<Integer,Integer> map=new HashMap<>();
int i=0;
int maxlength=0;
int j=0;
while(j<arr.length){
map.put(arr[j], map.getOrDefault(arr[j], 0) + 1);
    while(map.size()>2){
        int leftCount=map.get(arr[i])-1;
        if(leftCount==0){
            map.remove(arr[i]);
        }
        else {
                map.put(arr[i], leftCount);
             }
        i++;
    }
    maxlength=Math.max(maxlength,j-i+1);
    j++;
}
return maxlength;
}
public static void main(String[] args){
    int[]arr = {1,2,3,2,2};
        int ans = fruitIntoBaskets(arr);
        System.out.println("Maximum length: " + ans);
    }
}