class Solution {
    public int countPrimes(int n) {
        int count=0;
        if(n<=0){
            return 0;
        }
        boolean[] num=new boolean[n];
        Arrays.fill(num,true);
        for(int i=2;i<=Math.sqrt(n);i++){
            if(num[i]==true){
                for(int j=i*i;j<=n;j=j+i){
                    num[j]=false;
                }
            }
        }
        for(int i=2;i<n;i++){
            if(num[i]==true){
                count++;
            }
        }
        return count;
    }
}