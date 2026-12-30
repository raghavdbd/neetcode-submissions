class Solution {
    public boolean lemonadeChange(int[] bills) {
        int five_count=0;
        int ten_count=0;

        for(int i=0;i<bills.length;i++){
            int num= bills[i];
            if(num==5){
                five_count++;
            }else if(num==10){

                if(five_count>0){
                    five_count--;
                    ten_count++;
                }else{
                    return false;
                }

            }else{

                if(five_count>0 && ten_count>0){
                    five_count--;
                    ten_count--;
                }else if(five_count>=3){
                    five_count -=3;
                }else{
                    return false;
                }
            }
        }

        return true;
        
    }
}