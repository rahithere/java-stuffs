class Solution {
    public void reverseString(char[] s) {
        recursiveReverse(s, 0, s.length - 1);
    }

    public void recursiveReverse(char[] s, int start, int end){
        if (start >= end){
            return;
        }
        swap(s, start, end);

        //next function call
        recursiveReverse(s, start + 1, end - 1);
    }

    public void swap(char[] arr, int start, int end){
        char temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
    }
}