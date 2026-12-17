class Solution {
    public int removeDuplicates(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int n : nums){
            set.add(n);
        }
        int i = 0;
        Set<Integer> ts = new TreeSet<>(set);
        for(int n : ts){
            nums[i] = n;
            i++;
        }
        return i;
    }
}