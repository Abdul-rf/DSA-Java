package Arrays;

public class highestAltitude {

    public static void main(String args[]){

        int arr[] = {-4,-3,-2,-1,4,3,2};

        int output[] = new int[arr.length+1];

        output[0] = 0;
        
        for(int i=1;i<output.length;i++){
            output[i] = output[i-1] + arr[i-1];
        }

        int large = Integer.MIN_VALUE;

        for(int x : output){
            if(x > large){
                large = x;
            }
        }

        System.out.println(large);
    }
}
