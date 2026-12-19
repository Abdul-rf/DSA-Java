package Arrays;
//Buy and Sell Stocks
public class maxProfit {
    public static void main(String args[]){
        int a[] = {7,1,5,3,6,4};

        int minPrice = a[0];
        int maxprofit = 0;
        
        for(int i=1;i<a.length;i++){
            int profit = a[i] - minPrice;
            maxprofit = Math.max(maxprofit,profit);
            minPrice = Math.min(a[i],minPrice);
        }

        System.out.println(maxprofit);
    }
}
