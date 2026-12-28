
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = (int)Math.min(n - 1L, (long)i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }
        int sum = 0;
        int dark = 0;
        int count = 0;

        for (int i = 0; i < n; i++) {
            sum += diff[i];

            if (sum == 0) {
                dark++;
            } else {
                count += (dark + 2) / 3;
                dark = 0;
            }
        }
        count += (dark + 2) / 3;

        return count;
    }
}
