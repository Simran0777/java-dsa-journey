import java.util.Arrays;
public class FirstAndLastPosition{
    public static int[] searchInsertPosition(int [] arr,int target){
    int first=binarySearch(arr,target,true);
    int second=binarySearch(arr,target,false);
    return new int[] {first,second};
    }
    private static int binarySearch(int [] arr,int target,boolean isFirst){
        int low=0;
        int high=arr.length-1;
        int ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target){
                ans=mid;
                if(isFirst){
                  high=mid-1;
                   }
                   else{
                    low=mid+1;
                   }
            }
            else if(arr[mid]<target){
                 low=mid+1;
            }
               else{
                high=mid-1;
               }
            }
            return ans;
        }
        public static void main(String[] args){
        int [] arr={1,2,3,4,4,4,4,5};
        int target=4;
        System.out.println(Arrays.toString(searchInsertPosition(arr,target)));
        }
}