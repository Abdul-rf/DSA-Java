package Arrays;

public class LeftRightDifference {
    
    public static void main(String args[]){
        
        int a[] = {10,4,8,3};

        int n = a.length;

        int prefix[] = new int[n];
        prefix[0] = 0;

        for(int i=1;i<n;i++){
            prefix[i] = prefix[i-1] + a[i-1];
        }

        int suffix[] = new int[n];
        suffix[n-1] = 0;

        for(int i=n-2;i>=0;i--){
            suffix[i] = suffix[i+1] + a[i+1];
        }

        for(int i=0;i<n;i++){
            a[i] = Math.abs(prefix[i] - suffix[i]);
        }

        for(int x : a){
            System.out.println(x+" ");
        }

    }
}
