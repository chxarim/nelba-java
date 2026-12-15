class Solution {
    public int solution(int[] num_list) {
        int odd = 0;  // 홀수를 이어 붙일 변수
        int even = 0; // 짝수를 이어 붙일 변수

        for (int num : num_list) {
            if (num % 2 == 1) {
                odd = (odd * 10) + num;
            } else {
                even = (even * 10) + num;
            }
        }

        return odd + even;
    }
}