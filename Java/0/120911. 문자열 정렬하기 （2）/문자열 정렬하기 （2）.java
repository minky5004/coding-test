import java.util.Arrays;

class Solution {

    public String solution(String my_string) {
        
        my_string = my_string.toLowerCase();

        String [] arr = my_string.split("");
        
        Arrays.sort(arr);
        
        String temp = new String(Arrays.toString(arr));
        
        String answer = "";
        
        for (int i = 0; i < arr.length; i++) {
            
            answer += arr[i];
            
        }
        
        return answer;

    }

}