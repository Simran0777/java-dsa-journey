public class RansomNote{
    public static boolean ransomNote(String magazine,String ransomNote){
        if (ransomNote.length() > magazine.length()) return false;
       int[] str=new int[26];
       for(int i=0;i<magazine.length();i++){
         str[magazine.charAt(i)-'a']++;
         }
        for(int i=0;i<ransomNote.length();i++){
        str[ransomNote.charAt(i)-'a']--;
        if(str[ransomNote.charAt(i)-'a']<0){
         return false;
         }
         }
         return true;
        }
         public static void main(String[] args){
            String magazine="aab";
            String ransomNote="ab";
        System.out.println(ransomNote(magazine,ransomNote));
    }}