class Solution {
    private int gcd(int a, int b) {
    return b == 0 ? a : gcd(b, a % b);
}
    public int maxPoints(int[][] points) {
        if (points.length <= 2) {
    return points.length;
}

int maxPoints = 0;

for (int i = 0; i < points.length; i++) {

    Map<String, Integer> slopes = new HashMap<>();
    int duplicates = 0;
    int currentMax = 0;

    for (int j = i + 1; j < points.length; j++) {

        int dx = points[j][0] - points[i][0];
        int dy = points[j][1] - points[i][1];

        if (dx == 0 && dy == 0) {
            duplicates++;
            continue;
        }

        int gcd = gcd(Math.abs(dx), Math.abs(dy));

        dx /= gcd;
        dy /= gcd;

        if (dx < 0) {
            dx = -dx;
            dy = -dy;
        }

        if (dx == 0) {
            dy = 1;
        }

        String slope = dy + "/" + dx;

        slopes.put(slope, slopes.getOrDefault(slope, 0) + 1);

        currentMax = Math.max(currentMax, slopes.get(slope));
    }

    maxPoints = Math.max(maxPoints, currentMax + duplicates + 1);
}

return maxPoints;
        
    }
}