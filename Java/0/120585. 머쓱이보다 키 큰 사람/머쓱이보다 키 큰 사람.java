class Solution {

    public int solution(int[] array, int height) {

        int count = 0;

        for (int j : array) {

            if (j > height) {

                count++;

            }

        }

        return count;

    }

}