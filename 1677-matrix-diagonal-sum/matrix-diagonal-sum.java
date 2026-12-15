class Solution {
    public int diagonalSum(int[][] a) {
         int s=0;
         int n=a.length;
        for(int i=0;i<a.length;i++)
        {
         
           
                s+=a[i][i];
             s+=a[i][n-1-i];
        }
        if (n % 2 == 1) {
    s -= a[n / 2][n / 2];
}
        return s;
        
    }
}