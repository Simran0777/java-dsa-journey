import java.util.Scanner;
public class reversestr{
        public static void main(String[] args){
        System.out.print(isReverse("abc"));
    }
    public static String isReverse(String str){
       StringBuilder sb = new StringBuilder(str);
        int i=0;
        int j=sb.length()-1;
        while(i<j){
                char temp=sb.charAt(i);
                sb.setCharAt(i, sb.charAt(j));
                sb.setCharAt(j, temp);
                i++;
                j--;
            }
            return sb.toString();
        }
    }
