public class movezeros{
    public static void main(String[] args){
        int [] arr={0,0,1};
        movezeros(arr);
        for(int i=0;i<arr.length;i++){
        System.out.println(arr[i]);}
    }
    public static void movezeros(int [] arr){
        int n=arr.length;
        int i=0;
        int j=i+1;
        while(j<n){
            while(i<n && arr[i]!=0){
                i++;
            }
            if(j<=i){
                j=i+1;
            }
            while(j<n && arr[j]==0){
                j++;
            }
            if(i<n && j<n){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                i++;
                j++;
            }
        }
    }
}