class Solution {
    public boolean isSubsequence(String s, String t) {
        int i=0 , j=0;
       while(j<t.length())
       {
        if(i==s.length())
        return true;
        char ch= s.charAt(i);
        char ch1=t.charAt(j);
        if(ch == ch1)
        {
            i++;
            j++;
        }
        else
        j++;
       } 
       return i==s.length();
    }
}