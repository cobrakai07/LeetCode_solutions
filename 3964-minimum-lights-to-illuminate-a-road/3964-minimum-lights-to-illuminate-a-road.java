class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int [] diff = new int[n+1];
        for(int i=0;i<n;i++){
            int p = lights[i];
            if(p>0){
                int l = Math.max(0,i-p);
                int r = Math.min(n-1,i+p);

                diff[l]++;
                if(r+1<n)diff[r+1]--;
            }
        }

        boolean[] vis = new boolean [n];
        int curr = 0;
        for(int i=0;i<n;i++){
            curr+=diff[i];
            vis[i]=curr>0;
        }

        int ans =0;
        int i=0;
        while(i<n){
            if(vis[i]){
                i++;
                continue;
            }

            ans++;
            int bp = Math.min(i+1,n-1);
            int r = Math.min(n-1,bp+1);
             i=r+1;
        }

        return ans;
    }
}