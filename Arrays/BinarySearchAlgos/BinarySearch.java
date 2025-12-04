class Solution {
    public int search(int[] nums, int target) {
        int low = 0;
        int high = nums.length-1;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(nums[mid] == target) {
                return mid ;
            }
            else if (nums[mid]<target){
                low = mid +1;
            }
            else{
                high = mid -1;
            }
        }

        return  -1;
    }
}

public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {-1,0,3,5,9,12};
        int key = 9;
        Solution sol = new Solution();
        int idx = sol.search(arr, key);
        System.out.println(idx==-1? "not Found":"found at index : "+idx);
    }
}
