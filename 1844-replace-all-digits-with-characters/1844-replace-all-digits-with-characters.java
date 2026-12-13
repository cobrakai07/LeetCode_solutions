class Solution {
    public char shift(char c, int n){
        int ascii = c + n;
        return (char)ascii;
    }
    public String replaceDigits(String s) {
        
        int n = s.length();
        char[] arr = new char[n];

        for(int i=0;i<n;i++){
            if(s.charAt(i)>='0' && s.charAt(i)<='9'){
                arr[i] = shift(s.charAt(i-1),s.charAt(i)-'0');
            }else{
                arr[i] = s.charAt(i);
            }
        }

        return new String(arr);
    }
}