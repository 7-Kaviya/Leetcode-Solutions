class Solution {
    public int countSegments(String s) {
        String t=s.trim();
        int count=1;
        if(t==""){
            return 0;
        }
        for(int i=0;i<t.length();i++){
            if(t.charAt(i)==' '){
                count++;
            }
        }
        return count;
    }
}