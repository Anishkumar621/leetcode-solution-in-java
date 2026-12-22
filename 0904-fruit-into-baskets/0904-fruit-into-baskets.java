class Solution {
    public int totalFruit(int[] fruits) {
       int i=0 , max =0;
       HashMap<Integer,Integer> map = new HashMap<>();
       for(int j=0;j<fruits.length;j++)
       {
        if(map.containsKey(fruits[j]))
            map.put(fruits[j],map.get(fruits[j])+1);
        else
         map.put(fruits[j],1); 
       while(map.size()>2)
       {
        if(map.get(fruits[i])==1)
        map.remove(fruits[i]);
        else
         map.put(fruits[i],map.get(fruits[i])-1);
             i++;
       }
       max=Math.max(max,j-i+1);
       }
       return max;
    }
}