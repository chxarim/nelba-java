class Solution {
    public int solution(int a, int b) {
        int answer = 0;
        String strA = Integer.toString(a);
        String strB = Integer.toString(b);
        String ab = strA+strB;
        int num = Integer.parseInt(ab);
        int bum = 2*a*b;
        if(num == bum){
            
         answer = num;
        }else{
                
         answer = Math.max(num,bum);
      }
        return answer;
    }
}