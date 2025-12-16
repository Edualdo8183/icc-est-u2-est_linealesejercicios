package utils;

import java.util.LinkedList;
import java.util.Queue;

public class QueueUtils {

    public static boolean isPalindrome(String text) {
        Queue<Character> original = new LinkedList<>();
        Queue<Character> inverted = new LinkedList<>();
        Queue<Character> aux = new LinkedList<>();

        for (char c : text.toCharArray()) {
            original.add(c);
            aux.add(c);
        }

        while (!aux.isEmpty()) {
            char temp = aux.remove();
            int size = aux.size();

            for (int i = 0; i < size; i++) {
                aux.add(aux.remove());
            }

            inverted.add(temp);
        }

        while (!original.isEmpty()) {
            if (!original.remove().equals(inverted.remove())) {
                return false;
            }
        }

        return true;
    }
}
