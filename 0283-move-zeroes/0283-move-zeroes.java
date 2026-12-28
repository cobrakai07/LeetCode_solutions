class Solution {
    public void moveZeroes(int[] nums) {
        int fillPointer = 0;
        int n = nums.length;
        int movePointer = 0;
        
        while(movePointer<n){
            if(nums[movePointer]!=0){
                nums[fillPointer++] = nums[movePointer++];
            }else{
                movePointer++;
            }
        }

        while(fillPointer<n){
            nums[fillPointer++]=0;
        }

    }
}