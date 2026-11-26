class Solution {
    public boolean canAliceWin(int n) {
        int def=10;
        boolean ans=true;
        while(n>=def){
            n-=def;
            def--;
            ans=!ans;
        }
        return !ans;
    }
}
