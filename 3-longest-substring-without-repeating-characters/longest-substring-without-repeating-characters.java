class Solution {
    public int lengthOfLongestSubstring(String s) 
{
int l=0,r=0, max_l=0;
boolean v[]=new boolean[128];

while(r<s.length())
{

char c=s.charAt(r);
while(v[c]==true)
{
v[s.charAt(l)]=false;
l++;
}
v[c]=true;
r++;
max_l=Math.max(max_l,r-l);

}


return max_l;
        
    }
}