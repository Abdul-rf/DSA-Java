package Arrays;
import java.util.*;

public class maxFrequencySum{
    public static void main(String args[]){
        
        int a[] = {1,2,1,3,2,4};

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int x : a){
            map.put(x,map.getOrDefault(x,0)+1);
        }

        int max = 0;

        for(int key : map.keySet()){
            max = Math.max(max,map.get(key));
        }

        int result = 0;

        for(int key : map.keySet()){
            if(map.get(key) == max){
                result = result + map.get(key);
            }
        }

        System.out.println(result);
    }
}