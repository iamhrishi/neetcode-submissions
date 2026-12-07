class Solution {
    public boolean hasDuplicate(int[] nums) {
        // Set<Integer> set = new HashSet<>();

        // for(int num : nums){
        //     if(set.contains(num))
        //         return true;
        //     set.add(num);
        // }
        // return false;

        int n = nums.length;

        for(int i = 0; i < n - 1; i++){
            int curr = nums[i];
            for(int j = i + 1; j < n; j++){
                if(curr == nums[j]){
                    return true;
                }
            }
        }
        return false;
    }
}