class Solution {
    public int findMax(int piles[]){
        int maxEl=Integer.MIN_VALUE;
        for(int i=0;i<piles.length;i++){
            maxEl=Math.max(maxEl,piles[i]);
        }
        return maxEl;
    }
    public int findhour(int piles[],int mid){
        int totalhrs=0;
        for(int i=0;i<piles.length;i++){
            totalhrs+=Math.ceil((double)piles[i] / mid);
        }
        return totalhrs;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int low=1;
        int high=findMax(piles);
        while(low<=high){
            int mid=low+(high-low)/2;
            int totalhrs=findhour(piles,mid);
            if(totalhrs<=h){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return low;
    }
}