package Arrays;
import java.util.*;

public class mergeArrays{

    public static void main(String args[]){

        int arr1[] = {1,2,3,4,4};
        int arr2[] = {2,4,5,5};

        int first = 0;
        int second = 0;

        int result[] = new int[arr1.length+arr2.length];
        int k = 0;

        while(first < arr1.length && second < arr2.length){

            if(arr1[first] <= arr2[second]){
                result[k++] = arr1[first++];
            }
            else{
                result[k++] = arr2[second++];
            }

        }

        while(first < arr1.length){
            result[k++] = arr1[first++];
        }
        while(second < arr2.length){
            result[k++] = arr2[second++];
        }

        for(int x : result){
            System.out.print(x+" ");
        }
    }
}