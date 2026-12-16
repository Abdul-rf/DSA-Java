package Arrays;

public class pivotIndex {

    public static void main(String args[]){
        int a[] = {7,2,3,6,3};
        int n = a.length;

        int prefix[] = new int[n];
        prefix[0] = a[0];

        for(int i=1;i<n;i++){
            prefix[i] = prefix[i-1] + a[i];
        }

        int suffix[] = new int[n];
        suffix[n-1] = a[n-1];
        
        for(int i=n-2;i>=0;i--){
            suffix[i] = suffix[i+1] + a[i];
        }

        for(int i=0;i<n;i++){
            if(prefix[i] == suffix[i]){
            System.out.println(i);
            return;
            }
        }

        System.out.println("-1");
    }
    
}
