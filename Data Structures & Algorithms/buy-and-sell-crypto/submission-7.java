class Solution {
    public int maxProfit(int[] prices) {
        int l=0;
        int r=l+1;
        int maxp=0;
        while(r<prices.length){
            if(prices[l]>prices[r]){
                l=r;
                r=l+1;
            }
            else{
                maxp=Math.max(maxp,prices[r]-prices[l]);
                r++;               
            }
        }
        return maxp;

    }
}
