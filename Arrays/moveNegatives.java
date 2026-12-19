package Arrays;
import java.util.*;

public class moveNegatives {
    
    public static void main(String args[]){

        int a[] = {1, -1, 3, 2, -7, -5, 11, 6};

        int n = a.length;

        int low = 0;
        int high = n-1;

        for(int i=0;i<n;i++){
            if(a[low] < 0){
                int temp = a[low];
                a[low] = a[high];
                a[high] = temp;
                high--;
            }
            else{
                low++;
            }
        }


        for(int x : a){
            System.out.print(x+" ");
        }
    }
}
