class Solution {
    public int lengthOfLongestSubstring(String s) 
{
int l=0,r=0, max_l=0;
HashSet<Character> hs=new HashSet<>();

while(r<s.length())
{

char c=s.charAt(r);
while(hs.contains(c))
{
hs.remove(s.charAt(l));
l++;
}
hs.add(c);
r++;
max_l=Math.max(max_l,r-l);

}


return max_l;
        
    }
}