import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

class Solution {
    public boolean isValid(String s) {
        Deque<Character> pilha = new ArrayDeque<>();
        char[] chars = s.toCharArray();

        Map<Character, Character> pares = Map.of(')', '(', '}', '{', ']', '[');

        for(char letra : chars){
            if(letra == '(' || letra == '{' || letra == '['){
                pilha.push(letra);
            } else if(letra == ')' || letra == '}' || letra == ']'){
                if(pilha.isEmpty()){ return false; }
                
                if(!pilha.pop().equals(pares.get(letra))){
                    return false;
                }
            }
        }
        if(pilha.isEmpty()){
            return true;
        } else {
            return false;
        }
    }
}

// Time Complexity = O(n)
// Space Complexity = O(n)