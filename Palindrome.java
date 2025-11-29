// import java.util.*;
// class Palindrome{
//     public static boolean isPalindrome(String s){
//         String rev="";
//         for(int i=s.length()-1;i>=0;i--){
//             rev+=s.charAt(i);
//         }
//         return s.equals(rev);
//     }
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         String s = sc.next();
//         System.out.println(isPalindrome(s));
//         sc.close();
//     }
// }

import java.util.*;
class Palindrome{
    public static boolean isPalindrome(String s){
        int i=0;
        int j=s.length()-1; 
        while(i<j){
            if(s.charAt(i) != s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        if(isPalindrome(s)){
            System.out.println("Palindrome");
        }else{
             System.out.println("Not palindrom");
        }
        sc.close();
    }
}