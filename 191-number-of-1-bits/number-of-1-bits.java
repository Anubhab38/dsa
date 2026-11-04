class Solution {
    public String intTObin(int x){
        String ap = Integer.toBinaryString(x);
        return ap;
    }

    public int hammingWeight(int n) {
        int ap=0;
        String x=intTObin(n);

        for(int i=0; i<x.length(); i++){
            if(x.charAt(i)=='1'){
                ap=ap+1;
            }
        }
        return ap;
    }
}