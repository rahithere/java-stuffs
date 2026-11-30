class Solution {
    public int maximumGap(int[] nums) {
        //return at first if the array length less than 2
        if (nums.length < 2){
                return 0;
            }

        Arrays.sort(nums);


        //sorted now do the gap thing
        int start = 0;
        int end = start + 1;
        int gap = 0;
        while (end < nums.length){

            if (nums[end] - nums[start] > gap){
                gap = nums[end] - nums[start];
            }
            start += 1;
            end += 1;
        }
        return gap;
    }

    public void swap(int[] nums, int start, int end){
        int temp = nums[start];
        nums[start] = nums[end];
        nums[end] = temp;
    }

}