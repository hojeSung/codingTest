package Stack;

import java.util.Stack;

public class sol6 {
   public static void main(String[] args){
        sol6 sol = new sol6();
        int answer = sol.solution("baabaa");

        System.out.println(answer);
   }
   public int solution(String s){
       Stack<Character> stack = new Stack<Character>();

       for (int i = 0; i < s.length(); i++){
           char c = s.charAt(i);
           // 스택이 비어 있지 않고, 현재 문자와 스택의 맨 위 문자가 같으면
           if(!stack.isEmpty() && stack.peek() == c) {
               stack.pop(); // 스택의 맨 위 문자 제거
           }
           else{
               stack.push(c);
           }
       }
       return stack.isEmpty() ? 1 : 0;
   }
}
