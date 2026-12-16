public class stringmatch{ //Common Prefix
   public static void main(String[] args){
        String[] words = new String[]{"flower", "flow", "flight"};
        System.out.println(isMatch(words));
    }
    public static String isMatch(String[] words){
        if (words == null || words.length == 0){
           return "";
        }
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<words[0].length();i++){
            char ch=words[0].charAt(i);
        for(int j=1;j<words.length;j++){
            if(i==words[j].length() || ch!=words[j].charAt(i)){
                return sb.toString();
            }}
            sb.append(ch);
    }
    return sb.toString();
} }