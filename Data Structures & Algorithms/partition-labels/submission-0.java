
class Solution {
    public List<Integer> partitionLabels(String s) {
        Map<Character, int[]> rangeMap = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            int[] range = rangeMap.getOrDefault(
                s.charAt(i), new int[]{i, i}
            );

            range[1] = i;
            rangeMap.put(s.charAt(i), range);
        }

        List<List<Integer>> rangeArray = new ArrayList<>();

        for (int[] range : rangeMap.values()) {
            rangeArray.add(
                Arrays.stream(range)
                      .boxed()
                      .collect(Collectors.toCollection(ArrayList::new))
            );
        }

        return mergeOverlapSlots(rangeArray);
    }

    List<Integer> mergeOverlapSlots(List<List<Integer>> rangeArray) {
        int i = 0, j = 1;

        rangeArray.sort((a, b) ->
            Integer.compare(a.get(0), b.get(0))
        );

        while (j < rangeArray.size()) {
            List<Integer> a1 = rangeArray.get(i);
            List<Integer> a2 = rangeArray.get(j);

            if (a1.get(1) >= a2.get(0)) {
                a1.set(1, Math.max(a1.get(1), a2.get(1)));
                rangeArray.remove(j);
                continue;
            }

            i = j;
            j++;
        }

        List<Integer> result = new ArrayList<>();

        for (List<Integer> row : rangeArray) {
            result.add(row.get(1) - row.get(0) + 1);
        }

        return result;
    }
}
