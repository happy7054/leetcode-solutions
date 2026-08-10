class Solution {
    public String toHex(int num) {
        if (num == 0)
            return "0";
        String s = "";
        while(num != 0){
            int x = num & 15;
            if(x < 10)
                s = (char)('0' + x) + s;
            else
                s = (char)('a' + x - 10) + s;
            num >>>= 4;
        }
        return s;
    }
}