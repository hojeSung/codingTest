package HashMap;

import java.util.HashMap;

public class sol5 {
    public static void main(String[] args) {
        sol5 sol = new sol5();
        int N = 5; // 스테이지 갯수 : 5
        int[] stages = {2, 1, 2, 6, 2, 4, 3, 3}; // 스테이지 별 머물러 있는 인원들

        sol.solution(5, stages);
    }

    public int[] solution(int N, int[] stages) {

        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        int[] answer = {};
        // key-value : 스테이지 단계-통과인원
        for (int i : stages) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }
        System.out.println("스테이지 별 통과 인원 : " + map);
        // 단계별 확률을 구한다.
        for (int i = 1; i <= N ; i++) { // Stage (I) : 1,2,3,4,5
            // System.out.println(i);
            int totalNum = 0;
            int failNum = 0;
            for (int j : map.keySet()) { // key 단계 (J) : 1, 2, 3, 4, 6
                if(i <= j){
                    totalNum = totalNum + map.get(j); // 각 단계에 도전한 사람들
                }
                if(i == j){
                    failNum = failNum + map.get(j); // 각 단계별 실패한 사람들
                }
            }
            System.out.println(i +"단계 총합 :" + totalNum);
            System.out.println(i +"단계 실패 :" + failNum);
        }
        return answer;
    }
}
