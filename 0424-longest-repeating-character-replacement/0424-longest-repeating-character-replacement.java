class Solution {
    public int characterReplacement(String s, int k) {
        int j=0 ,ans =0, maxFreq=0;
        int[] arr = new int[26];
        for(int i=0;i<s.length();i++)
        {
        arr[s.charAt(i) - 'A']++;
        int windLen = i-j+1;
        maxFreq=Math.max(arr[s.charAt(i) - 'A'],maxFreq);
        if(windLen - maxFreq >k)
        {
            arr[s.charAt(j) - 'A']--;
            j++;
        }
        ans = Math.max(ans,i-j+1);
        }
        return ans;
    }
}