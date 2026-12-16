package Arrays;

public class peakIndex {

    public static void main(String args[]){

        int a[] = {1,2,1,3,4,5,6,1};

        int n = a.length;

        int low = 0;
        int high = n-1;

        while (low<high) {
            int mid = low + (high-low)/2;
            if(a[mid]<a[mid+1]){
                low = mid+1;
            }
            else{
                high = mid;
            }
        }

        System.out.println(low);
    }
    
}
