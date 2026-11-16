class Solution {

    public int minEatingSpeed(int[] piles, int h) {

        if (piles == null || piles.length == 0) return -1;

        int max = Arrays.stream(piles).max().getAsInt();

        return binarySearch(1, max, h, piles);
    }

    public long calculateHours(int[] piles, int speed) {

        long hours = 0;

        for (int pile : piles) {
            hours += (pile + (long) speed - 1) / speed;
        }

        return hours;
    }

    public int binarySearch(int min, int max, int h, int[] piles) {

        if (min > max) return min;

        int mid = min + (max - min) / 2;

        long hours = calculateHours(piles, mid);

        if (hours <= h) {
            return binarySearch(min, mid - 1, h, piles);
        }

        return binarySearch(mid + 1, max, h, piles);
    }
}
