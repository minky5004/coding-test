class Solution {

    public int[] solution(int[] array) {

        int max_answer = 0;
        
        int index = 0;

        for (int i = 0; i < array.length; i++) {

            if (max_answer < array[i]) {

                max_answer = array[i];
                
                index = i;

            }

        }

        int [] answer = {max_answer, index};

        return answer;

    }
}