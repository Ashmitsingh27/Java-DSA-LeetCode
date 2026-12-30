class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> seennum = new HashSet<>();
        for(int num : nums){
            if(seennum.contains(num)){
                return true;
            }
            seennum.add(num);
        }
        return false;
    }
}