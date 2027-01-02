class Solution {
    public boolean containsDuplicate(int[] a) {
       HashSet<Integer> hs=new HashSet<>();
       for(int a1:a)
       {
        if(!hs.add(a1))
        {
            return true;
        }
       }
       return false;
    }
}