class Solution {
    ArrayList<Integer> findTwoElement(int arr[]) {
        ArrayList<Integer> list = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        int n = arr.length;
        long l = (long)n * (n + 1) / 2;
        long sum = 0;
        int repeated = 0;

        for (int i = 0; i < n; i++) {
            sum += arr[i];

            if (map.containsKey(arr[i])) {
                repeated = arr[i];
            } else {
                map.put(arr[i], 1);
            }
        }

        long missing = l - sum + repeated;

        list.add(repeated);
        list.add((int)missing);

        return list;
    }
}