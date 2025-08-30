package Programmers.Level1;

import java.util.HashMap;
// https://school.programmers.co.kr/learn/courses/30/lessons/178871

public class solution3 {
    public static void main(String[] args){
       // ["mumu", "soe", "poe", "kai", "mine"]	["kai", "kai", "mine", "mine"]
       String[] players = {"mumu", "soe", "poe", "kai", "mine"};
       String[] callings = {"kai", "kai", "mine", "mine"};

       solution3 sol = new solution3();
       sol.solution(players, callings);
    }

    public String[] solution(String[] players, String[] callings) {

        String[] answer = {}; // 정답 고정
        HashMap<String,Integer> map = new HashMap<>(); // 이름, 현재순위

        int rank = 0; // 순위

        for(String player : players){ // 이름, 현재순위 map
            map.put(player,rank);
            rank ++;
        }

        for(String calling : callings){
            int idx = map.get(calling);

            String tmp = players[idx-1];
            players[idx-1] = players[idx];
            players[idx] = tmp;

            map.put(players[idx-1],idx-1);
            map.put(players[idx],idx);


        }
        return players;
    }
}
