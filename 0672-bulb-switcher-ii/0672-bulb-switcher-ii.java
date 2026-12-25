class Solution {
    public int flipLights(int n, int presses) {
        Set<Integer> set = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {
            int count = Integer.bitCount(mask);

            if (count <= presses && (presses - count) % 2 == 0) {
                int[] bulbs = new int[Math.min(n, 6)];

                for (int i = 0; i < bulbs.length; i++) {
                    int status = 1;

                    if ((mask & 1) != 0) status ^= 1;
                    if ((mask & 2) != 0 && (i + 1) % 2 == 0) status ^= 1;
                    if ((mask & 4) != 0 && (i + 1) % 2 == 1) status ^= 1;
                    if ((mask & 8) != 0 && i % 3 == 0) status ^= 1;

                    bulbs[i] = status;
                }

                int encoded = 0;

                for (int i = 0; i < bulbs.length; i++) {
                    encoded |= (bulbs[i] << i);
                }

                set.add(encoded);
            }
        }

        return set.size();
    }
}