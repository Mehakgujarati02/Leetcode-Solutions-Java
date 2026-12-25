class Solution {
    public int flipLights(int n, int presses) {
        if(presses== 0 || n== 0){
            return 1;
        }
        if(n== 1) return 2;
        if(n== 2) return presses== 1 ? 3: 4;
        if(presses== 1) return 4;//when n>= 3

        return presses== 2 ? 7: 8;//if m==2 then 7 otherwise 8 configurations  
    }
}//tc:- O(1), sc:- O(1)