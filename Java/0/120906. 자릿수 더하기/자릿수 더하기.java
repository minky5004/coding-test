class Solution {
    
    public int solution(int n) {
        
        int answer = 0;
        
        String [] temp = (String.valueOf(n)).split("");
        
        for (int i = 0; i < temp.length; i++) {
            
            answer += Integer.parseInt(temp[i]);
            
        }
        
        return answer;
        
    }
    
}