class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n, i + lights[i] + 1);

                diff[left]++;
                diff[right]--;
            }
        }
        int coverage = 0;
        int darkLength = 0;
        int answer = 0;
        for (int i = 0; i < n; i++) {
            coverage += diff[i];

            if (coverage > 0) {
                answer += (darkLength + 2) / 3;
                darkLength = 0;
            } else {
                darkLength++;
            }
        }
        answer += (darkLength + 2) / 3;

        return answer;
    }
}