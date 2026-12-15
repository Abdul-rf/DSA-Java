package Arrays;

public class waterContainer {

    public static void main(String[] args){

        int arr[] = {1,8,6,2,5,4,8,3,7};

        int left = 0;
        int right = arr.length - 1;
        int result = Integer.MAX_VALUE;

        while(left < right){

            int width = right - left;
            int h = Math.min(arr[left],arr[right]);
            int area = width * h;

            if(area < result){
                result = area;
            }

            if(arr[left] > arr[right]){
                left++;
            }
            else{
                right--;
            }
        }

        System.out.println("Maximum Water in container :"+result);
    
    }
}
