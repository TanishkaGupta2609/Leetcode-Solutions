class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> valToIndex = new HashMap<>();
        
        // 1. Store each number's current index
        for (int i = 0; i < nums.length; i++) {
            valToIndex.put(nums[i], i);
        }
        
        // 2. Apply each replacement in O(1) time
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];
            
            int idx = valToIndex.get(oldVal);
            nums[idx] = newVal;
            
            valToIndex.remove(oldVal);
            valToIndex.put(newVal, idx);
        }
        
        return nums;
    }
}