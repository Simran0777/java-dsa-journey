public class MinSubarraySum{
public static int minSum(int[] arr,int target){
int i=0;
int j=0;
int sum=0;
int minLen=Integer.MAX_VALUE;
while(j<arr.length){
    sum=sum+arr[j];
    while(sum>=target){
      minLen=Math.min(minLen,j-i+1);
      sum=sum-arr[i];
      i++;
    }
    j++;
}
return minLen == Integer.MAX_VALUE ? 0 : minLen;
}
public static void main(String[] args){
    int[]arr={2,3,1,2,4,3};
    int target=7;
    int ans = minSum(arr,target);
    System.out.println("Minimum length: " + ans);
    }
}