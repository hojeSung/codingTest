package Stack;

import java.util.ArrayDeque;

public class sol3 {
    public static void main(String[] args){
        String s = "(())";
        sol3 sol = new sol3();
        System.out.println(sol.solution(s));
    }

    private boolean solution(String s){
        ArrayDeque<Character> stack = new ArrayDeque<>();

        char[] a = s.toCharArray(); // (())()

        for(char c : a){
            if(c == '('){
                stack.push(c);
                System.out.println(stack);
            }
            else{
                if(stack.isEmpty()|| stack.pop() == c){
                    System.out.println("c의 값:"+c);
                    return false;
                }
            }
            System.out.println(stack);
        }
        System.out.println(stack);
        return stack.isEmpty();
    }

}
