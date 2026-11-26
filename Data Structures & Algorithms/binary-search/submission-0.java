class Solution {
    public int search(int[] nums, int target) {
        int low = 0;
        int high = nums.length-1;
        for(int i=0;i<=nums.length;i++){
            int midpos=(low+high)/2;
            int midnum=nums[midpos];
            if(midnum==target){
                return midpos;
            }
            if(midnum<target){
                low=midnum+1;
            }
            else{
                high=midnum-1;
            }
        }
        return -1;
    }
}
