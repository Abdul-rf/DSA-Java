package Arrays;

public class MaxMin {
    
    public static void main(String args[]){
        int arr[] = {5,3,2,6,1,8};
        max(arr);
        min(arr);
    }

    static void max(int arr[]){
        int largest = Integer.MIN_VALUE;
        for(int x : arr){
            if(largest < x){
                largest = x;
            }
        }
        System.out.println(largest);
    }

    static void min(int arr[]){
        int smallest = Integer.MAX_VALUE;
        for(int x : arr){
            if(smallest > x){
                smallest = x;
            }
        }
        System.out.println(smallest);
    }
}
