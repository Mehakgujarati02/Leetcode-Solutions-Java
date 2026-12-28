class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        // required variable
        int[] arr = lights;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {

                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;

                if (right + 1 < diff.length) {
                    diff[right + 1]--;
                } 
            }
        }

        boolean[] visible = new boolean[n];

        int cur = 0;
        for (int i = 0; i < n; i++) {
            cur += diff[i];
            visible[i] = cur > 0;
        }

        int ans = 0;
        int i = 0;

        while (i < n) {
            if (visible[i]) {
                i++;
                continue;
            } 
            ans++;

            int bulbPos = Math.min(i + 1, n - 1);

            int left = Math.max(0, bulbPos - 1);
            int right = Math.min(n - 1, bulbPos + 1);

            for (int k = left; k <= right; k++) {
                visible[k] = true;
            }

            i = right + 1;
        }
        return ans;
    }
}