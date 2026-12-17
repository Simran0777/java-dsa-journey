public class SearchInsertPosition{
    public static int searchInsertPosition(int [] arr,int target){
        int low=0;
        int high=arr.length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target){
                return mid;
            }
            else if(arr[mid]<target){
                 low=mid+1;
            }
               else{
                high=mid-1;
               }
            }
            return low;
        }
        public static void main(String[] args){
        int [] arr={1,2,3,4,6};
        int target=5;
        System.out.println(searchInsertPosition(arr,target));
        }
     }