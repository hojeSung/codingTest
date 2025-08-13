package HashMap;

public class sol4 {
    public int solution(String[][] clothes) {
        int answer = 0;
        System.out.println(clothes.length);

        //
        System.out.println(clothes[0][1]);
        System.out.println(clothes[1][1]);
        System.out.println(clothes[2][1]);


        return answer;
    }

    public static void main(String[] args) {
        sol4 sol = new sol4();
        String[][] clothes = {{"yellow_hat", "headgear"},
                {"blue_sunglasses", "eyewear"},
                {"green_turban", "headgear"}};

        sol.solution(clothes);

        System.out.println(clothes.length);
    }
}
