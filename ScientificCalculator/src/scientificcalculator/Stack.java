package scientificcalculator;

import scientificcalculator.Complex;
import scientificcalculator.Exceptions.EmptyStackException;
import java.util.Deque;
import java.util.LinkedList;

public class Stack {
    private Deque<Complex> stack;

    public Stack() {
        this.stack = new LinkedList<>();
    }

    // Rimuove tutti gli elementi dallo stack
    public void clear() {
        stack.clear();
    }

    // Rimuove l'ultimo elemento (top) dallo stack
    public void drop() {
        if (stack.isEmpty()) {
            throw new EmptyStackException("Cannot drop from an empty stack.");
        }
        stack.pop();
    }

    // Inserisce una copia dell'ultimo elemento nello stack
    public void dup() {
        if (stack.isEmpty()) {
            throw new EmptyStackException("Cannot duplicate from an empty stack.");
        }
        Complex top = stack.peek();
        stack.push(new Complex(top.getRealPart(), top.getJPart()));
    }

    // Scambia gli ultimi due elementi nello stack
    public void swap() {
        if (stack.size() < 2) {
            throw new EmptyStackException("Insufficient operands for swap.");
        }
        Complex top = stack.pop();
        Complex second = stack.pop();
        stack.push(top);
        stack.push(second);
    }

    // Inserisce una copia del penultimo elemento nello stack
    public void over() {
        if (stack.size() < 2) {
            throw new EmptyStackException("Insufficient operands for over.");
        }
        Complex top = stack.pop();
        Complex second = stack.pop();
        stack.push(second);
        stack.push(top);
        stack.push(second);
    }
}

