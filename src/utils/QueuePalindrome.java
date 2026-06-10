package utils;

public class QueuePalindrome {
    public boolean isPalindrome(String s) {
        
        s = s.replaceAll("\\s+", "").toLowerCase();
        
      
        java.util.Queue<Character> queue = new java.util.LinkedList<>();
        java.util.Stack<Character> stack = new java.util.Stack<>();
        
   
        for (char c : s.toCharArray()) {
            queue.add(c);
            stack.push(c);
        }
        
    
        while (!queue.isEmpty()) {
            if (queue.poll() != stack.pop()) {
                return false; 
            }
        }
        
        return true;
    }
    
}
