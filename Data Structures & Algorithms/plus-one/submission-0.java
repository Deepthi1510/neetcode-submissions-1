class Solution {
    public int[] plusOne(int[] digits) {
        int dig=digits.length-1;
        for(int i=digits.length-1;i>=0;i--){
            digits[i]=digits[i]+1;
            if(digits[i]>9){
                digits[i]=0;
                continue;
            }else{
                return digits;
            }
        }
        int[] result = new int[digits.length + 1];
        result[0] = 1;
        return result;
    }
}
