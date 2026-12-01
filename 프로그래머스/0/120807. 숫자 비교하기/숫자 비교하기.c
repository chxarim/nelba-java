#include <stdio.h>
#include <stdbool.h>
#include <stdlib.h>

int solution(int num1, int num2) {
    int answer = 0;
    
    if (num1 == num2) {
        answer = 1;
    } else {
        answer = -1; // 또는 0 (문제 요구사항에 맞게 설정)
    }
    
    return answer;
}