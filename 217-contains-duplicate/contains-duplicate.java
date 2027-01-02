class Solution {
    public boolean containsDuplicate(int[] a) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<a.length;i++)
        {
        hm.put(a[i],hm.getOrDefault(a[i],0)+1);

        }
        if(hm.size()==a.length)
        {
            return false;
        }
        return true;
    }
}