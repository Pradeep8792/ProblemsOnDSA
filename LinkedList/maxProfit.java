package LinkedList;

public class maxProfit {
    public static int  dailyProfit(int dailyStockPrice[])
    {
        int max=0;
    
        if(dailyStockPrice==null)
        {
            return max;
        }
        if(dailyStockPrice.length==1)
        {
            return max;
        }
        for(int buy=0;buy<dailyStockPrice.length;buy++)
        {
            for(int sell=buy+1;sell<dailyStockPrice.length;sell++)
            {
                int minProfit=dailyStockPrice[buy];
                int maxprofit=dailyStockPrice[sell];
                int profti=maxprofit-minProfit;
                 max=Math.max(profti,max);
                 if(minProfit>max)
                 {
                    System.out.println("Buying price "+maxprofit+" Selling price "+minProfit+" profit is "+max);
                 }
                    max=Math.max(profti,max);
            }    
        }
        return max;
    }

    public static int maxProfitOptimised(int daily_Profit[])
    {
        int maxProfit=0;
        if(daily_Profit==null)
        {
            return 0;
        }
        if(daily_Profit.length==1)
        {
            return 0;
        }
        int minValue = daily_Profit[0];
        for(int day =1;day <daily_Profit.length;day++)
        {
            maxProfit=daily_Profit[day]-minValue;
            if(minValue<daily_Profit[day])
            {
                minValue=daily_Profit[day];
            }    
        }
        return maxProfit;
    }
    public static void main(String[] args) {
        int dailyStockPrice[]={5,10,15,6,7,4,9,8,1};
        int dailyStockPrice1[]={5,10,15,6,7,4,9,8,1};
        
        System.out.println("Maximum profit "+dailyProfit(dailyStockPrice));
        int min = maxProfitOptimised(dailyStockPrice1);
       System.out.println(min);


    }
}
