package Strings;
import java.util.*;

public class reverseVowels {
    
    public static void main(String arrgs[]){

        char ch[] = {'R','e','v','e','r','s','e'};

        int left = 0;
        int right = ch.length - 1;

        while(left < right){

            while(left < right && !isVowel(ch[left])){
                left++;
            }

            while(left < right && !isVowel(ch[right])){
                right--;
            }

            char temp = ch[left];
            ch[left] = ch[right];
            ch[right] = temp;
            left++;
            right--;
        }

        System.out.println(Arrays.toString(ch));
    }

    static boolean isVowel(char ch){
        return "aeiouAEIOU".indexOf(ch) != -1;
    }
}
