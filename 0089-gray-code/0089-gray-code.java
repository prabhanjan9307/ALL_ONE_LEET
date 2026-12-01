import java.util.*;
class Solution {
    public List<Integer> grayCode(int n) {
        int c=1<<n;
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<c;i++)
        {
            list.add(i^(i>>1));
        }
        return list;
    }
}