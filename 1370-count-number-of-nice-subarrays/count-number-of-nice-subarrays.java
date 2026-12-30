class Solution {
    public int numberOfSubarrays(int[] a, int k) {
        return countAtmost(a,k)-countAtmost(a,k-1);
    }
    private int  countAtmost(int a[],int k)
    {
        int l=0,r=0,n=a.length,c=0;
        while(r<n)
        {
                k-=(a[r]&1);
            while(k<0)
            {
               
                    k+=(a[l]&1);
                l++;
            }
            c+=r-l+1;
            r++;
        }
        return c;
    }

}