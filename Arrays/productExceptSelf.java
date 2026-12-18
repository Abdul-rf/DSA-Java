package Arrays;

public class productExceptSelf {

    public static void main(String args[]){
        int a[] = {1,2,3,4};

        int n = a.length;

        int prefix[] = new int[n];
        prefix[0] = a[0];

        for(int i=1;i<n;i++){
            prefix[i] = prefix[i-1] * a[i];
        }

        int suffix[] = new int[n];
        suffix[n-1] = a[n-1];

        for(int i=n-2;i>=0;i--){
            suffix[i]  = suffix[i+1] * a[i];
        }

        int result[] = new int[n];
        result[0] = suffix[1];
        result[n-1] = prefix[n-2];
        
        for(int i=1;i<n-1;i++){
            result[i] = prefix[i-1] * suffix[i+1];
        }

        for(int x : result){
            System.out.print(x+" ");
        }
    }
}
