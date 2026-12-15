package Arrays;

import java.util.*;

public class sortedArray {

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        if(isSorted(arr)){
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }

        sc.close();
    
    }

    static boolean isSorted(int arr[]){

        for(int i = 0; i< arr.length-1;i++){
            if(arr[i] > arr[i+1]){
                return false;
            }
        }

        return true;
    }
}
