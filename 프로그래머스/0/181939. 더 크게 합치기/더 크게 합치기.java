class Solution {
    public int solution(int a, int b) {
        String strA = Integer.toString(a);
        String strB = Integer.toString(b);
        String ab = strA+strB;
        String ba = strB+strA;
        int num = Integer.parseInt(ab);
        int bum = Integer.parseInt(ba);
        
        int answer = Math.max(num,bum);
        
        return answer;
    }
}