package HashMap;

import java.util.HashMap;

public class sol3 {
    public boolean solution(String[] phone_book) {
        boolean answer = true;

        HashMap<String, Integer> map = new HashMap<>();
        int value = 0;

        for (String s : phone_book) {
            map.put(s, value);
            value = value + 1;
        }

        for(int i = 0 ; i < phone_book.length ; i++){
            for(int j = 0 ; j < phone_book[i].length() ; j++){
                if(map.containsKey(phone_book[i].substring(0,j))){
                    answer = false;
                    return answer;
                }
            }
        }
        return answer;
    }

    public static void main(String[] args) {
        sol3 sol = new sol3();
        String[] phone_book = {"1119", "97674223", "1195524421"};
        // boolean flag = sol.solution(phone_book);

        //System.out.println(flag);
    }
}
