import java.util.Stack;
import utils.SignValidator;
import utils.StackSorter;
import utils.QueueUtils;

public class Main {

    public static void main(String[] args) {
        runSignValidator();
        runStackSorter();
        runQueuePalindrome();
    }

    private static void runSignValidator() {
        SignValidator signValidator = new SignValidator();

        String cadena1 = "{[()]}";
        String cadena2 = "{[(])}";

        System.out.println("Cadena: " + cadena1 + " es valida? " + signValidator.isValid(cadena1));
        System.out.println("Cadena: " + cadena2 + " es valida? " + signValidator.isValid(cadena2));
        System.out.println();
    }

    private static void runStackSorter() {
        Stack<Integer> stack = new Stack<>();
        stack.push(5);
        stack.push(1);
        stack.push(4);
        stack.push(2);

        System.out.println("Stack original: " + stack);
        StackSorter.sort(stack);
        System.out.println("Stack ordenado: " + stack);
        System.out.println();
    }

    private static void runQueuePalindrome() {
        String palabra1 = "ana";
        String palabra2 = "radar";
        String palabra3 = "java";

        System.out.println("Palabra: " + palabra1 + " es palindromo? " + QueueUtils.isPalindrome(palabra1));
        System.out.println("Palabra: " + palabra2 + " es palindromo? " + QueueUtils.isPalindrome(palabra2));
        System.out.println("Palabra: " + palabra3 + " es palindromo? " + QueueUtils.isPalindrome(palabra3));
    }
}
