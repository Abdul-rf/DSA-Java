package Strings;

public class reverseWord{

    public static void main(String args[]){

        String s = "a good    example";

        String[] arr = s.trim().split(" ");


        String rev = "";

        for(int i=arr.length-1;i>=0;i--){
            if(arr[i].trim().length() >= 1){
                rev = rev + arr[i];
                if(i < arr.length){
                    rev = rev + " ";
                }
            }
        }

        System.out.println(rev);
    }
}