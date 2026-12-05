class Solution {
    public int minRange(int a, int b, int c) {
        if(a == b && b == c) return 0;

        if(a == b ){
            if(a+b < c){
                return Math.abs(a);
            }
            return Math.abs(a-c);
        }
        if(c == b ){
            if(c+b < a){
                return Math.abs(c);
            }
            return Math.abs(a-c);
        }
        if(a == c ){
            if(a+c < b){
                return Math.abs(a);
            }
            return Math.abs(b-c);
        }

        int min = Math.min(a , Math.min(b , c));
        int max = Math.max(a , Math.max(b , c));
        int center = 0;

        if(a != max && a != min) center = a;
        if(b != max && b != min) center = b;
        if(c != max && c != min) center = c;

        if(center + min < max){
            max = center + min;
        }

        return max - min;
    }
}