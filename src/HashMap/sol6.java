package HashMap;

public class sol6 {
    public static void main(String[] args) {
        sol6 sol = new sol6();
        int[] schedules = {700, 800, 1100};
        int[][] timelogs = {{710, 2359, 1050, 700, 650, 631, 659}
                , {800, 801, 805, 800, 759, 810, 809}
                , {1105, 1001, 1002, 600, 1059, 1001, 1100}};
        int startday = 5;
        int answer = sol.solution(schedules, timelogs, startday);
        System.out.println("정답 : " + answer);
    }

    public int solution(int[] schedules, int[][] timelogs, int startday) {
        int answer = 0;

        for (int i = 0; i < schedules.length; i++) { // schedules = 700, 800, 1100
            int x = 0;
            for (int j = 0; j < timelogs[i].length; j++) { // 0,1,2,3,4,5,6
                // System.out.println(i + "번째 줄" + j + "번째 값" + timelogs[i][j]);
                if (startday % 7 == 0 || startday % 7 == 6) // 출근날이 주말일 경우
                {
                    System.out.println("##_금일은 주말_##");
                } else { // 출근날이 평일일 경우
                    if(schedules[i] + 10 >= timelogs[i][j]){
                        x = x + 1;
                    }
                }
                startday = startday + 1;
            }
            if(x==5){
                answer = answer + 1;
            }
        }
        return answer;
    }
}
