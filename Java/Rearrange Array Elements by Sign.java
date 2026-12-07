class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] pov = new int[nums.length/2];
        int[] neg = new int[nums.length/2];
        int k=0;
        int j=0;
        for(int i =0 ; i < nums.length ; i++){
            if(nums[i]>0){
                pov[k++]=nums[i];
            }
            else{
                neg[j++]=nums[i];
            }
        }
        int i=0;
        k=0;
        j=0;
        while(i<nums.length){
            nums[i++]=pov[k++];
            nums[i++]=neg[j++];
        }
        return nums;
        
    }
}
