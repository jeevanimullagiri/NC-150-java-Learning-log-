import java.util.ArrayList;
import java.util.List;

class Solution {
    public String encode(List<String> strs) {
        int l=strs.size();
        String s="";
        for(int i=0;i<l;i++){
            s=s+strs.get(i).length()+"#"+strs.get(i);
        }
        return s;
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int j = i;
            while (str.charAt(j) != '#') {
                j++;
            }
            int len = Integer.parseInt(str.substring(i, j));
            i = j + 1;
            res.add(str.substring(i, i + len));
            i = i + len;
        }
        return res;
    }
}

