package Programmers.Level1;

import java.util.Arrays;

/*
 * https://school.programmers.co.kr/learn/courses/30/lessons/340213?language=java
 * */
public class solution {
    public static void main(String[] args) {
        solution sol = new solution();
        String answer = sol.sol("34:33", "13:00", "00:55", "02:55", new String[]{"next", "prev"});

        System.out.println(answer);
    }

    public String sol(String video_len, String pos, String op_start, String op_end, String[] commands) {
        String answer = "";

        int videoLen = stringTosecond(video_len); // 동영상 길이
        int Pos = stringTosecond(pos); // 재생 위치
        int opStart = stringTosecond(op_start); // 오프닝 시작
        int opEnd = stringTosecond(op_end); // 오프닝 종료

        // 오프닝 시작 - 종료 위치 사이에 있는지 구별한다.
        Pos = isPosWithinOpRange(Pos, opStart, opEnd);

        for (String command : commands){
            if(command.equals("next")){
                Pos = Pos + 10;
                if(Pos > videoLen){ // 동영상의 마지막 위치를 뛰어 넘는 경우
                    Pos = videoLen;
                }
                Pos = isPosWithinOpRange(Pos, opStart, opEnd);
            }
            else if(command.equals("prev")){
                Pos = Pos - 10;
                if(Pos < 0){ // 동영상의 시작위치 보다 음수 인 경우
                    Pos = 0;
                }
                Pos = isPosWithinOpRange(Pos, opStart, opEnd);
            }
        }
        // 초를 분으로 변경한다.
        answer = formatSecondsToMMSS(Pos);

        return answer;
    }
    // 초를 분으로 변경한다.
    public String formatSecondsToMMSS(int totalSeconds) {
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    // 시작 위치를 기준으로 판단
    int isPosWithinOpRange(int Pos, int opStart, int opEnd){
        if ((opStart < Pos) && (Pos < opEnd)) {
            Pos = opEnd;
        }
        return Pos;
    }
    // 분(min) 형태의 문자열을 초(second)로 변환한다.
    int stringTosecond(String min) {

        String[] parts = min.split(":"); // ["34", "33"]

        int minutes = Integer.parseInt(parts[0]); // 34
        int seconds = Integer.parseInt(parts[1]); // 33

        int totalSeconds = (minutes * 60) + seconds;

        return totalSeconds;
    }
}
