class Solution {
    public String solution(int[] numLog) {
        String answer = "";
        
        for (int i = 1; i < numLog.length; i++) {
        int log = numLog[i] - numLog[i - 1]; 
        // 지금 바라보고 있는 수 i와, i 의 이전수와 뺀다, 
        // 이로써 변화량을 알수 있다 (변화량을 알면 무엇을 입력했는지알아낸다)
            if (log == 1) {
                answer += "w";
            } else if (log == -1) {
                answer += "s";
            } else if (log == 10) {
                answer += "d";
            } else if (log == -10) {
                answer += "a";
            }
   
}
        
        return answer;
    }
}