import java.util.*;

public class AlphaNumeric {

    public static String checkType(String s) {

        boolean hasLetter = false;
        boolean hasNum = false;
        boolean hasOther = false;

        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);

            if(c >= '0' && c <= '9'){
                hasNum = true;
            }
            else if((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')){
                hasLetter = true;
            }
            else{
                hasOther = true;
            }
        }

        if(hasOther) return "Normal";
        if(hasNum && hasLetter) return "Alphanumeric";
        if(hasNum) return "Numeric";
        if(hasLetter) return "Alphabetic";

        return "Empty";
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.println(checkType(s));
        sc.close();
    }
}