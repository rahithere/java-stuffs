class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        List<List<Integer>> result = new ArrayList<>();
        int diff = Integer.MAX_VALUE;
        Arrays.sort(arr);

        //array is sorted

        if (arr.length >= 2){
            for (int i = 0; i < arr.length - 1; i++) {
            int currentDiff = arr[i + 1] - arr[i];

            if (currentDiff < diff) {
            diff = currentDiff;
    }
}
        }

        // iterate
        int start = 0;
        int end = start + 1;
        
        while (end < arr.length){
            if ((arr[end] - arr[start]) == diff){
                List<Integer> pair = new ArrayList<>();
                
                pair.add(arr[start]);
                pair.add(arr[end]);
                result.add(pair);
            }
            start++;    
            end++;
        }
        return result;
    }
}