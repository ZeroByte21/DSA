public class Strings{

    public static String Substring(String str,int si,int ei){
        String newstr = "";
        for(int i = si;i < ei;i++){
            newstr += str.charAt(i);
        }
        return newstr;
    }

    //using StringBuilder
    public static StringBuilder Substring1(String str, int si,int ei){
        StringBuilder sb = new StringBuilder("");
        for(int i = si;i<ei;i++){
            sb.append(str.charAt(i));
        }
        return sb;
    }

    //String compression
    public static String String_Compress(String str){
        StringBuilder sb = new StringBuilder();
        for(int i = 0;i<str.length();i++){
            sb.append(str.charAt(i));
            int count = 1;
            while(i < str.length()-1 && str.charAt(i) == str.charAt(i+1)){
                count++;
                i++;
            }
            if(count > 1){
                sb.append(count);
            }
        }
        return sb.toString();
    }
    public static void main(String args[]){
    }
}