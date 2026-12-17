import java.util.Scanner;
public class MaxConsecutiveOnes{
public static int maxConsecutiveOnes(int[] arr,int k){
int i=0;
int maxlength=0;
int j=0;
int flip=0;
while(j<arr.length){
    if(arr[j]==0){
        flip++;
    }
    while(flip>k){
        if(arr[i]==0){
            flip--;
        }
        i++;
    }
    maxlength=Math.max(maxlength,j-i+1);
    j++;
}
return maxlength;
}
public static void main(String[] args){
    int[]arr={1,0,1,1,0,0,1,1,1,0,1,1,0,0,0,0,1,1};
    Scanner scanner=new Scanner(System.in);
        System.out.print("Enter flip number : ");
        int k = scanner.nextInt();
        int ans = maxConsecutiveOnes(arr, k);
        System.out.println("Maximum length: " + ans);
        scanner.close();
    }
}