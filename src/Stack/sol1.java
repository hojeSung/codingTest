package Stack;

import java.util.Stack;

public class sol1 {
    public static void main(String[] args){
        Stack<Integer> stack = new Stack<>();
        // 스택에 데이터 푸시
        stack.push(1);
        stack.push(2);

        //스택이 비어 있는지 확인
        System.out.println(stack.isEmpty());

        System.out.println(stack.pop());
        System.out.println(stack.pop());

        System.out.println(stack.isEmpty());
    }
}
