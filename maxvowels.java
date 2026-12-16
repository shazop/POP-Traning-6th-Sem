class Solution {
    public boolean vow(char ch){
            return ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'; 
        }
    public int maxVowels(String s, int k) {
        int cnt=0;
        for(int i=0;i<k;i++){
            char ch=s.charAt(i);
            if(vow(ch)){
                cnt++;
            }
        }
            int max =cnt;
            for(int i=k;i<s.length();i++){
                if(vow(s.charAt(i-k))){
                    cnt--;
                }
                if(vow(s.charAt(i))){
                    cnt++;
                }
            max = Math.max(max,cnt);
            }
            if(max==k){
                return k;
            }
            return max;
    }
}
