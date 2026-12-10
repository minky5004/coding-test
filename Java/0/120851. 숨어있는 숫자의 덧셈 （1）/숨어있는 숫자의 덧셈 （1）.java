import java.util.Arrays;

class Solution {

    public int solution(String my_string) {

        String [] numbers = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9"};

        String [] my_strings = my_string.split("");

        int answer = 0;


        for (int i = 0; i < my_strings.length; i++) {
            
            if (Arrays.asList(numbers).contains(my_strings[i])) {
                
                answer += Integer.parseInt(my_strings[i]);
                
            }
            
        }
        
   
        return answer;

    }

}