public class MaxProfit{

    public int maxProfit(int[] prices){
        if(prices == null || prices.length == 0){
            return 0;
        }
         int minprice = prices[0];
         int maxProfit = 0;
        
        for(int i = 1 ; i < prices.length ; i++ ){
            int profitToday = prices[i] - minprice;
            if(profitToday > maxProfit ){
                maxProfit = profitToday;
            }
            if(prices[i] < minprice ){
                minprice = prices[i];
            }
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        System.out.println(new Solution().maxProfit(new int[]{7,1,5,3,6,4}));
    }
}
