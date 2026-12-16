class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        //Im thinking middle has to be some sort of the answer.
        //the eating rate when applied to the array should not exceed the h. 

       int left = 1;
       int right = 0;
       for(int pile : piles){
        right = Math.max(right, pile); 
       }
       int result = right;
       while(left <= right){
        int k = (left + right) /2;
        long totalTime = 0;

        for(int p: piles){
            totalTime += Math.ceil((double) p/k);
        }
        if(totalTime <= h){
            result = k;
            right= k-1;
        }else{
            left = k + 1;
        }

       }
       return result;





        
    }
}
