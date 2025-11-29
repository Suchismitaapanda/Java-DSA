import java.util.*;
class CurrentNewDay{
    public static String currentDay(String day, int n){
        String[] days={"Monday","Tuesday", "Wednesday","Thursday","Friday","Saturday","Sunday"};
        int index=-1;
        for(int i=0;i<7;i++){
            if(days[i].equals(day)){
                index=i;
                break;
            }
        }
        int newIndex=(index+n)%7;
        return days[newIndex];
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String day = sc.next();
        int n = sc.nextInt();
        System.out.println(currentDay(day, n));
        sc.close();
    }
}
