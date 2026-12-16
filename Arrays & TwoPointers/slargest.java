public class slargest{
    public static void main(String[] args){
        int [] arr={1,1,2,3,5,5,4};
        int ans=slargest(arr);
        System.out.println(ans);
    }
    public static int slargest(int [] arr){
        int n=arr.length;
        int largest=arr[0];
        int slargest=Integer.MIN_VALUE;
        for(int i=1;i<n;i++){
            if(arr[i]>largest){
                slargest=largest;
                largest=arr[i];
            }
            else if(arr[i]!=largest && arr[i]>slargest){
                slargest=arr[i];
            }
        }
        return slargest;
    }
}