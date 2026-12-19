package Strings;

public class day {

    public static void main(String args[]){
        String s = "2019-01-09";
        int year = (s.charAt(0) - '0')*1000 +  (s.charAt(1) - '0')*100 +  (s.charAt(2) - '0')*10 + (s.charAt(3) - '0');
        int month = (s.charAt(5) - '0')*10 + (s.charAt(6) - '0');
        int day = (s.charAt(8) - '0')*10 + (s.charAt(9) - '0');

        int days[] = {0,31,28,31,30,31,30,31,31,30,31,30,31};

        if(isLeapYear(year)){
            days[2] = 29;
        }

        int result = 0;

        for(int i=0;i<month;i++){
            result = result + days[i];
        }

        result =  result + day;

        System.out.println(result);

    }

    static boolean isLeapYear(int year){
        if((year % 400 == 0) || (year % 100 != 0 && year % 4 == 0)){
            return true; 
        }
        return false;
    }
}
