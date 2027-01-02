class Solution {
    public int secondHighest(String s) {
        int f=-1;
        int k=-1;
        for(int i=0;i<s.length();i++){
            char a=s.charAt(i);
            if(a>=58 || a<48){
                continue;
            }
            else if(a>f){
                k=f;
                f=a;
            }
            if(a<f && a>k){
                k=a;
            }
        }
        char ans=(char)k;
        return Character.getNumericValue(ans);
    }
}