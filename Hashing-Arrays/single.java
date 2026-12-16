public class single{
public static void singleEle(int[]arr){
    int xor=0;
        for(int i=0;i<arr.length;i++){
            xor=xor^arr[i]; }
            System.out.println(xor);
    }
    public static void main(String[] args){
        int[] arr={1,6,1,8,6,8,5};
        singleEle(arr);
    }
}