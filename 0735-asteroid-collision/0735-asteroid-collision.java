class Solution {
    public int[] asteroidCollision(int[] asteroids) {
      Stack<Integer> st = new Stack<>();
      for(int i=0;i<asteroids.length;i++)
      {
        if(st.isEmpty() || asteroids[i]>0)
          st.push(asteroids[i]);
          else
          {
            while(!st.isEmpty() )
            {
                if(st.peek()<0)
                {
                    st.push(asteroids[i]);
                    break;
                }
                    if(st.peek()==Math.abs(asteroids[i]) )
                {
                    st.pop();
                    break;
                }
                else if(st.peek() >Math.abs(asteroids[i]))
                break;
                else
                  {
                    st.pop();
                    if(st.isEmpty())
                    {
                      st.push(asteroids[i]);
                      break;
                    }
                  }
            }
          }
      }
      int[] arr= new int[st.size()];
      for(int i=arr.length-1;i>=0;i--)
      {
         arr[i]=st.pop();
      } 
      return arr;
    }
}