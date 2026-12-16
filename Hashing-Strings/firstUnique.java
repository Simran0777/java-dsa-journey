public class firstUnique{
    public static void findUnique(String str){
        int[] freq=new int[26];
        for(int i=0;i<str.length();i++){
        freq[str.charAt(i)-'a']++;
         }
         for(int i=0;i<str.length();i++){
         if(freq[str.charAt(i)-'a']==1){
         System.out.println(i);
         break;
         }}
        }

        public static void main(String[] args){
        String str="loveleetcode";
        findUnique(str);
       
    }
}