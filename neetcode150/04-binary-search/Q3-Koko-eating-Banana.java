class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int start = 1;
        int end = 0;

        // Find maximum pile
        for(int pile : piles){
            end = Math.max(end,pile);
        }

        while(start <= end){
            int mid = start + (end - start) / 2;

        long hours = 0;

        //Calculate total hours
        for(int pile : piles){
            hours += (pile + mid - 1) / mid;
        }

        if(hours <= h){
            //Valid speed, try smaller
            end = mid -1;
        }else{
            //too slow,, try faster
            start = mid + 1;
        }
        }
        return start;
    }
}
