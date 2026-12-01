class Solution {
    public int minStoneSum(int[] piles, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int c :piles){
            pq.add(c);
        }
        while(k!=0){
        int top = pq.poll();
        int m = top-top/2;
        pq.add(m);
        k--;
        }
        int sum =0;
        for(int c :pq){
            sum +=c;
        }
        return sum;
    }
}