import java.util.HashSet;
public class LongestUniqueSubstring{
public static int longestUniqueSubstring(String str){
if (str == null || str.isEmpty()) {
    return 0;
    }
HashSet<Character> set=new HashSet<>();
int i=0;
int longest=0;
int j=0;
while(j<str.length()){
    char ch=str.charAt(j);
    while(set.contains(ch)){
         set.remove(str.charAt(i));
         i++;
    }
    set.add(ch);
    longest = Math.max(longest, j - i + 1); 
    j++;
}
return longest;
}
public static void main(String[] args){
    String str="abcbad";
    int ans = longestUniqueSubstring(str);
    System.out.println("Longest Unique Substring: " + ans);
    }
}