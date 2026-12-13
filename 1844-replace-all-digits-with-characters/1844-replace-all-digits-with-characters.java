class Solution {
    public String replaceDigits(String s) {
        StringBuffer sb=new StringBuffer(s);

        for(int i=1;i<s.length();i+=2){

            int ch_idx=s.charAt(i-1)-'a';
            int val=s.charAt(i)-'0'+ch_idx;

            char ch=(char)('a'+val);
            sb.setCharAt(i,ch);

        }
        return sb.toString();
    }
}