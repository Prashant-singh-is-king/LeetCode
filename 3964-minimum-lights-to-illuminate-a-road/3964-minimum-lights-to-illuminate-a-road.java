
class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int count = 0;

        int[] diff = new int[n + 1];
        boolean[] visible = new boolean[n];

        // Step 1: Difference Array
        for(int i = 0; i < n; i++) {
            if(lights[i] > 0) {

                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Calculate visibility using prefix sum
        int active = 0;

        for(int i = 0; i < n; i++) {
            active += diff[i];

            if(active > 0) {
                visible[i] = true;
            }
        }

        // Step 3: Greedy placement
        for(int i = 0; i < n; i++) {

            if(!visible[i]) {

                int bulb = Math.min(i + 1, n - 1);

                int left = Math.max(0, bulb - 1);
                int right = Math.min(n - 1, bulb + 1);

                for(int j = left; j <= right; j++) {
                    visible[j] = true;
                }

                count++;
            }
        }

        return count;
    }
}
