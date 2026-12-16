package Arrays;

public class rotateArray {

    public static void main(String args[]){
        int arr[] = {1,2,3,4,5,6,7};
        int n = arr.length;
        int k = 3;

        reverse(arr,0,n-k-1);
        reverse(arr,n-k,n-1);
        reverse(arr, 0, n-1);

        for(int x : arr){
            System.out.print(x+" ");
        }

    }

    static void reverse(int arr[],int left,int right){
        while(left < right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
}
