public class duplicates{
     public static int duplicates(int [] arr){
        int i=0;
        int n=arr.length;
        if(n==0){
            return 0;
        }
        for(int j=1;j<n;j++){
            if(arr[i]!=arr[j]){
                i++;
                arr[i]=arr[j];
            }
        }
        return i+1;
    }
    public static void main(String[] args){
        int [] arr={1,1,2,3,3,4,4,4,5};
        int n=duplicates(arr);
        System.out.println(n);
    }
}