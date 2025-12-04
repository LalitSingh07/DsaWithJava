class Solution1 {
    public int searchInsert(int[] nums, int target) {
        int low =0;
        int high = nums.length-1;
        if(nums[high] < target) return high+1;
        int idx = -1;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(target <= nums[mid]){
                idx = mid;
                high = mid-1;
            }
            else{
                low = mid +1;
            }
        }
        return idx;
    }
}

public class Searchinsert {
    public static void main(String[] args) {
        int[] arr = {-1,0,3,5,9,12};
        int key = 0;
        Solution1 sol = new Solution1();
        int idx = sol.searchInsert(arr, key);
        System.out.println("item should be at : "+ idx);
    }
    
}
