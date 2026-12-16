class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> set=new HashSet<>();
        int current=n;
        int sum=0;
        while(set.contains(current)==false){
            set.add(current);
            while(current>0){
                int digit=current%10;
                sum=sum+(digit*digit);
                current=current/10;
            }
            current=sum;
            sum=0;
            if(current==1){
                return true;
            }
        }
        return false;
    }
}
