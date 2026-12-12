class Solution {

    public int[] solution(int n) {

        String temp = "";

        for (int i = 1; i <= n; i++) {

            if (n % i == 0) {

                temp += i + " ";

            }

        }

        String [] temp_answer = temp.split(" ");

        int[] answer = new int[temp_answer.length];


        for (int i = 0; i < temp_answer.length; i++) {

            answer[i] = Integer.parseInt(temp_answer[i]);

        }

        return answer;

    }

}