class Solution {
    public int thirdMax(int[] nums) {
        
        if (nums.length < 3){
            return max(nums);

        }

        for (int i = 0; i <= nums.length - 2; i++) {
            for (int j = 1; j <= nums.length -i -1; j++) {
                if (nums[j] < nums[j-1]){
                    swap(nums, j, j-1);
            }
        }
    }

 int count = 1;
    int min = nums[nums.length - 1];
    for (int i = nums.length - 1; i >= 0; i--) {
        if(nums[i] < min){
            min = nums[i];
            count++;
        }
        
        if (count == 3){
            break;
        }
    }
    if (count < 3){
        return max(nums);
    }
    return min;

    }
    static void swap(int[] nums, int first, int second){
    int temp = nums[first];
    nums[first] = nums[second];
    nums[second] = temp;
}

static int max(int[] nums){
    int max = nums[0];
    for (int i = 1; i < nums.length; i++) {
        if (nums[i] > max){
            max = nums[i];
        }
    }
    return max;
}
}