class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashMap<Integer,Integer> set=new HashMap<>();
        for(int num:nums)
        {
            if(set.containsKey(num))
            return true;
            else
            {
                set.put(num,set.getOrDefault(num,0)+1);
            }
        }
        return false;
    }
}