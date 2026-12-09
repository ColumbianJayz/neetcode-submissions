class Solution {
    public int search(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();


        for(int i = 0; i < nums.length; i++){
            if(!map.containsKey(nums[i])){
                map.put(nums[i], i);
            }
        }
        if(map.containsKey(target)){
            return map.get(target);
        }
        return -1;
    }
}
