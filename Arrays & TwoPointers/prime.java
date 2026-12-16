import java.util.Scanner;
public class prime{
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        System.out.print("Enter a number=");
        int n=scanner.nextInt();
        boolean ans=isPrime(n);
        System.out.println(ans);
        scanner.close();
    }
    public static boolean isPrime(int n){
        if(n<=1){
            return false;
        }
        for(int i=2; i*i<=n; i++){
            if(n%i == 0){
                return false;
            }
        }
        return true;
    }
}