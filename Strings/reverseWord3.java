package Strings;

public class reverseWord3 {

    public static void main(String args[]){
        String s = "Abdul Khadeer Shaik";

        char ch[] = s.toCharArray();

        int low = 0;

        for(int high = 0 ;high <= ch.length;high++){
            if(high == ch.length || ch[high] == ' '){
                int left = low;
                int right = high - 1;
                while(left < right){
                    char temp = ch[left];
                    ch[left] = ch[right];
                    ch[right] = temp;
                    left++;
                    right--;
                }
                low = high + 1;
            }
        }
         String rev = new String(ch);
        System.out.println(rev);
    }
}
