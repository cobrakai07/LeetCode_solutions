class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int secondMax = -1;
        for(char c: s.toCharArray()){
            if(c>='a' && c<='z')continue;
            int num = c - '0';
            if(max<num){
                secondMax = max;
                max = num;
            }else if(secondMax<num && num!=max){
                secondMax = num;
            }
        }
        return secondMax;
    }
}