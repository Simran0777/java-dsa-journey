public class majority{
public static void findMajority(int[]arr){
  int candidate=0;
  int count=0;
  for(int i=0;i<arr.length;i++){
    if(count==0){
        candidate=arr[i];
    }
    if(arr[i]!=candidate){
        count--;
    }
    else{
        count++;
    }
  }
int verifyCount = 0;
        for (int num : arr) {
            if (num == candidate) {
                verifyCount++;
            }
        }

        if (verifyCount > arr.length / 2) {
            System.out.println(candidate);
        } else {
            System.out.println("No majority element");
        }
    }
    public static void main(String[] args){
        int[] arr={1,6,6,6,4,8,6,6,6,5,6};
        findMajority(arr);
    }
}