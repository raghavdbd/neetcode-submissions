class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int sum=0;

        for(int i=0;i<piles.length;i++){
           sum= Math.max(sum,piles[i]);
        }

        int start=1;
        int end= sum;
        int ans=0;

        while(end>=start){

            int mid = start + (end - start) / 2;

            if(ispossible(piles,h,mid)){
                ans= mid;
                end=mid-1;


            }else{
                start=mid+1;
            }
        }

        return ans;

        
    }

    public boolean ispossible(int piles[], int height, int mid){

        long tot=0;

        for(int i=0;i<piles.length;i++){

            if(piles[i]%mid==0){
                tot+= piles[i]/mid;
            }else{
                tot+= (piles[i]/mid)+1;
            }
        }

        if(tot<=height){
            return true;
        }
        return false;



    }
}
