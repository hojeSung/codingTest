package Stack;

import java.util.Stack;

public class sol4 {
    public String solution (int decimal){
        Stack<Integer> stack = new Stack<>();  // 스택 : FILO

        int pNum = decimal; // 문제의 값
        int subNum; // 나눠진 값
        int stackNum; // 스택의 숫자 ..

        while(true){ // 계속해서 나눈다.
            subNum = pNum / 2; // 몫
            stackNum = pNum % 2; // 나머지
            stack.push(stackNum);
            pNum = subNum;

            if(pNum == 1){
                stack.push(pNum);
                break;
            }
        }

        System.out.println("stack :" + stack);

        // String의 + 연산은 시간 복잡도 측면에서 성능이 좋지 않다.
        // 따라서 StringBuilder를 사용했다.
        StringBuilder binary = new StringBuilder();
        while(!stack.isEmpty()){
            binary.append(stack.pop());
        }

        System.out.println(binary.toString());

        return binary.toString();
    }

    public static void main(String[] args) {
        sol4 s = new sol4();
        String solution = s.solution(10);

        System.out.println(solution);
    }
}
