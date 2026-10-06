class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int sum = 0;
        int n = cardPoints.length;
        int total =0;
        for(int i =0;i<n;i++){
            total +=cardPoints[i];
        }
        for(int i =0;i<n-k;i++){
            sum +=cardPoints[i];
        }
        int j =0;
        int mx = total-sum;
        for(int i =n-k;i<n;i++){
            sum -=cardPoints[j];
            sum +=cardPoints[i];
            mx = Math.max(mx,total-sum);
            j++;
        }
        return mx;
    }
}