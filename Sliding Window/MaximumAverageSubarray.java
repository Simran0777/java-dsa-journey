import java.util.Scanner;
public class MaximumAverageSubarray{
public static double maxAvgSubarray(int[] arr,int k){
int i=0;
int sum=0;
for(int x=0;x<k;x++){
    sum=sum+arr[x];
}
int maxSum=sum;
int j=k;
while(j<arr.length){
    sum=sum+arr[j]-arr[i];
    maxSum=Math.max(sum,maxSum);
    i++;
    j++;
}
return ((double)maxSum/k);
}
public static void main(String[] args){
    int[]arr={1, 12, -5, -6, 50, 3};
    Scanner scanner=new Scanner(System.in);
        System.out.print("Enter window size (k): ");
        int k = scanner.nextInt();
        double ans = maxAvgSubarray(arr, k);
        System.out.println("Maximum Average: " + ans);
        scanner.close();
    }
}