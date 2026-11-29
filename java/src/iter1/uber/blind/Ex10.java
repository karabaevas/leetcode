package iter1.uber.blind;

import java.util.ArrayList;
import java.util.List;

//https://leetcode.com/problems/encode-and-decode-strings/description/
public class Ex10 {

    static void main() {
        Ex10 ex10 = new Ex10();
        String encode = ex10.encode(List.of("Hello", "World"));
        ex10.decode(encode);
    }

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String s : strs){
            sb.append(s.length());
            sb.append(",");
            sb.append(s);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        int idx = 0;
        int num = 0;

        List<String> res = new ArrayList<>();

        while(idx < str.length()){
            char ch = str.charAt(idx);
            if(Character.isDigit(ch)){
                num = num * 10 +  ch-'0';
                idx++;
            } else if (ch == ','){
                idx++;
                StringBuilder sb = new StringBuilder();
                while(num >0){
                    sb.append(str.charAt(idx));
                    num--;
                    idx++;
                }
                res.add(sb.toString());
            }
        }

        return res;
    }
}
