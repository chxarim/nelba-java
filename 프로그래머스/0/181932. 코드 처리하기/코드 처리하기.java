class Solution {
    public String solution(String code) {
        StringBuilder answer = new StringBuilder();
        int mode = 0;

        for (int idx = 0; idx < code.length(); idx++) {
            char current = code.charAt(idx);

            if (current == '1') {
                
                mode = 1 - mode; 
            } else {
                
                if (idx % 2 == mode) {
                    answer.append(current);
                }
            }
        }


        return answer.length() == 0 ? "EMPTY" : answer.toString();
    }
} 