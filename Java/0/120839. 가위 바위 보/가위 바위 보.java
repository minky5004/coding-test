class Solution {

    public String solution(String rsp) {

        String answer = "";

        String[] arr = rsp.split("");

        String[] ans = new String[arr.length];

        for (int i = 0; i < arr.length; i++) {

            if (arr[i].equals("2")){

                ans[i] = "0";

            } else if (arr[i].equals("0")){

                ans[i] = "5";

            } else if (arr[i].equals("5")){

                ans[i] = "2";

            }

        }
        
        for (int i = 0; i < ans.length; i++) {
            
            answer += ans[i];
            
        }
        
        return answer;

    }

}