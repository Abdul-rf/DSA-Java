package Arrays;
import java.util.*;


public class secondLargest{

    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int arr[] = new int[n];

        for(int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        largest(n,arr);

        sc.close();
    }

    static void largest(int n , int arr[]){
        
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for(int i = 0;i <n;i++){
            if(arr[i] > first){
                second = first;
                first = arr[i];
            }
            else if(arr[i] > second && arr[i] != first){
                second = arr[i];
            }
        }

        if(second == Integer.MIN_VALUE){
            System.out.println("No second largest element");
        }
        else{
            System.out.println("Second largest element is: " + second);
        }
    }
}