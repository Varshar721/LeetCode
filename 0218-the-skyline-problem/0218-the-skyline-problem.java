class Solution {
    public List<List<Integer>> getSkyline(int[][] buildings) {
        List<List<Integer>> result = new ArrayList<>();

Arrays.sort(buildings, (a, b) -> Integer.compare(a[0], b[0]));

PriorityQueue<int[]> pq = new PriorityQueue<>(
    (a, b) -> Integer.compare(b[0], a[0])
);

int i = 0;
int n = buildings.length;

while (i < n || !pq.isEmpty()) {

    int x;

    if (pq.isEmpty() || (i < n && buildings[i][0] <= pq.peek()[1])) {
        x = buildings[i][0];

        while (i < n && buildings[i][0] == x) {
            pq.offer(new int[]{buildings[i][2], buildings[i][1]});
            i++;
        }
    } else {
        x = pq.peek()[1];
    }

    while (!pq.isEmpty() && pq.peek()[1] <= x) {
        pq.poll();
    }

    int height = pq.isEmpty() ? 0 : pq.peek()[0];

    if (result.isEmpty() || result.get(result.size() - 1).get(1) != height) {
        result.add(Arrays.asList(x, height));
    }
}

return result;
        
    }
}