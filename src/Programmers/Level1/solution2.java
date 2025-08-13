package Programmers.Level1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

/*
* https://school.programmers.co.kr/learn/courses/30/lessons/250121
* ["코드 번호(code)", "제조일(date)", "최대 수량(maximum)", "현재 수량(remain)"]
* data에서 ext 값이 val_ext보다 작은 데이터만 뽑은 후, sort_by에 해당하는 값을 기준으로 오름차순으로 정렬
* */
public class solution2 {
    public static void main(String[] args){
        solution2 sol2 = new solution2();
        // [code, date, maximum, remain]
        int[][] data = {{1, 20300104, 100, 80},
                        {2, 20300804, 847, 37},
                        {3, 20300401, 10, 8}};
        String ext = "date";
        int val_ext = 20300501;
        String sort_by = "remain"; // 오름차순으로 정렬

        sol2.solution(data, ext, val_ext, sort_by);
    }

    public int[][] solution(int[][] data, String ext, int val_ext, String sort_by) {

        int[][] answer;

        HashMap<String, Integer> map = new HashMap<>();
        List<int[]> list = new ArrayList<>();

        // S1. 기준이 되는 값들을 map 으로 정리한다. → 기준되는 값 Value 추출
        map.put("code",0);
        map.put("date",1);
        map.put("maximum",2);
        map.put("remain",3);

        int idx = map.get(ext); // 배열별 정렬 인덱스
        int sortIdx = map.get(sort_by); // 배열별 오름차순 인덱스

        for(int i = 0 ; i < data.length ; i++) {
            if(data[i][idx] < val_ext){
               list.add(data[i]);
            }
        }

        list.sort(Comparator.comparing(r->r[sortIdx])); // list를 배열로 ..

        return list.toArray(new int[list.size()][]); // 리스트를 이중배열로 ..
    }
}
