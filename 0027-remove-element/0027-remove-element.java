class Solution {
    public int removeElement(int[] nums, int val) {
        int re=0;
        int i=0;
        int j=nums.length-1;
        int n=0;
        while(i<j){
            if(nums[i]==val&&nums[j]!=val){
                n=nums[i];
                nums[i]=nums[j];
                nums[j]=n;
                i++;
            }else if(nums[j]==val){
                j--;
            }else{
                i++;
            }  
        }
        for(int s:nums){
            if(s!=val){
                re++;
            }
        }
        return re;
    }
}