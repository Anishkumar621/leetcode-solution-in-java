class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int[] freq = new int[1001];
        for(int i=0;i<nums1.length;i++)
        {
            freq[nums1[i]]++;
        }
        int n = Math.min(nums1.length , nums2.length);
        int[] res = new int[n];
        int count=0;
        for(int i=0;i<nums2.length;i++)
        {
               if(freq[nums2[i]] >0){
                  res[count]=nums2[i];
               freq[nums2[i]]--;
               count++;
        }
        }
        int arr[] = new int[count];
        for(int j=0;j<count;j++)
        {
            arr[j]=res[j];
        }
        return arr;
    }
}