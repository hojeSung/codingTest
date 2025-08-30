package Programmers.Level1;

// 문제 : https://school.programmers.co.kr/learn/courses/30/lessons/147355?language=java

public class solution4 {
    public static void main(String[] args) {
        solution4 sol4 = new solution4();

        String t = "500220839878";
        String p = "7";

        int a = sol4.solution(t, p);

        System.out.print("a :"+ a);
    }
// "500220839878"	"7"
    public int solution(String t, String p) {
        int answer = 0;
        int pLengthSub = p.length(); // - 1;
        int cnt = 0;

        for (int i = 0; i < t.length(); i++) {
           int tmp = Integer.parseInt(t.substring(i, pLengthSub));
           System.out.println("tmp 의 숫자 : " + tmp);

           System.out.println("p의 숫자 : " + p);
           pLengthSub++;
           if(tmp <= Integer.parseInt(p)){
               answer++;
           }
           // System.out.println(t.length()-3);
           if(i == (t.length()-p.length())){
               break;
           }
        }
        return answer;
    }
}
