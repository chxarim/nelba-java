class Solution {
    public int solution(int a, int b, int c) {
        int sum1 = a + b + c;
        int sum2 = (a * a) + (b * b) + (c * c);
        int sum3 = (a * a * a) + (b * b * b) + (c * c * c);

        if (a == b && b == c) {
            // 세 숫자가 모두 같은 경우
            return sum1 * sum2 * sum3;
        } else if (a != b && b != c && a != c) {
            // 세 숫자가 모두 다른 경우
            return sum1;
        } else {
            // 두 숫자만 같은 경우
            return sum1 * sum2;
        }
    }
}