class Solution {
    public String solution(String my_string) {
        
        String[] my_strings = my_string.split("");
        
        String answer = "";

        for (int i = 0; i < my_strings.length; i++) {

            if (my_strings[i].equals(my_strings[i].toUpperCase())) {
                
                my_strings[i] = my_strings[i].toLowerCase();
                
            } else {
                
                my_strings[i] = my_strings[i].toUpperCase();
                
            }
            
        }

        for (int i = 0; i < my_strings.length; i++) {
            
            answer = answer + my_strings[i];
            
        }

        return answer;
        
    }
    
}