class Solution2 {
    public int[] searchRange(int[] nums, int target) {
        int[] ans  = new int[]{-1,-1};
        int low = 0;
        int high = nums.length-1;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(nums[mid] == target){
                ans[0] = mid;
                high = mid-1;
            }
            else if(nums[mid] < target){
                 low = mid+1;
            }
            else high = mid-1;
        }
        low = ans[0]==-1?0:ans[0];
        high = nums.length-1;
            while(low <= high){
            int mid = low + (high-low)/2;
            if(nums[mid] == target){
                ans[1] = mid;
              low = mid+1;
            }
            else if(nums[mid] <target){
                 low = mid+1;
            }
            else  high = mid-1;
        }
 

        return ans;
    }
}


public class FirstAndLastElement {
    public static void main(String[] args) {
        int[] arr = {-1,0,3,5,9,9,9,12};
        int key = 0;
        Solution2 sol = new Solution2();
        int[] idx = sol.searchRange(arr, key);
        System.out.println(idx[0]+","+idx[1]);
    }
}
