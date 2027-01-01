package DSA;

public class BuyLowSellHigh {

    //leetcode prob 121
     static void maxProfit(int[] num){
        int minprice=num[0];
        int maxProfit=0;
        for(int n:num){
            minprice=Math.min(minprice,n);
            maxProfit=Math.max(maxProfit,n-minprice);
        }
        System.out.println(maxProfit);
    }
    public static void main(String[] args){
         int[] stock={1,2,5,3,6,2};
         maxProfit(stock);
    }
}
