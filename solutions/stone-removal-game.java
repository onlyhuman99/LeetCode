class Solution {
    public boolean canAliceWin(int N) {
        int res = 0;
        for(int i = 10; N > 0; i--){
            N -= i;
            if(N == 0) break;
            res++;
        }
        return (res % 2 == 0);
    }
}