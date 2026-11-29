class Solution {
    public boolean isNStraightHand(int[] h, int k) {
        int n = h.length;
        if (n % k != 0)
            return false;
        Arrays.sort(h);
        for (int i = 0; i < n; i++)
            if (h[i] >= 0 && !f(h, k, i))
                return false;
        return true;
    }
    boolean f(int[] h, int k, int i) {
        int x = h[i]+1,c=1;
        h[i++]= -1;
        while (i<h.length&&c<k) {
            if (h[i] == x) {
                h[i] = -1;
                x++;
                c++;
            }
            i++;
        }
        return c == k;
    }
}