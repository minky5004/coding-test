import java.util.Arrays;

class Solution {

    public String solution(String my_string) {

        String [] my_strings = my_string.split("");

        String [] vowels = {"a", "e", "i", "o", "u"};

        for  (int i = 0; i < my_strings.length; i++) {

            if (Arrays.asList(vowels).contains(my_strings[i])) {
                
                my_strings[i] = "";

            }

        }

        String answer = "";
        
        for (int i = 0; i < my_strings.length; i++) {
            
            answer = answer + my_strings[i];
            
        }

        return answer;

    }
}