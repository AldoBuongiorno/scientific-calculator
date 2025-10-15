package fxmlprove;

import fxmlprove.Exceptions.EmptyStackException;
import java.util.Deque;

public class Operation {
    private Deque<Complex> stack;

    public Operation(Deque<Complex> stack) {
        this.stack = stack;
    }

    /*
     *  Method to insert a complex number on the top of the stack
     */
    public void insert(Complex num) {
        stack.addFirst(num);
    }

    // Esegue l'operazione di addizione
    public void add() {
        
        if (stack.isEmpty()) {
            throw new EmptyStackException("Insufficient operands for addition.");
        }
        else if (stack.size() < 2){
            Complex num = stack.removeFirst();
            stack.addFirst(new Complex(num.getRealPart() * 2, num.getJPart() * 2));
        }
        else {
            Complex num2 = stack.removeFirst();
            Complex num1 = stack.removeFirst();
            stack.addFirst(new Complex(num1.getRealPart() + num2.getRealPart(),
                    num1.getJPart() + num2.getJPart()) );
        }
    }

    // Esegue l'operazione di sottrazione
    public void sub() {
        if (stack.isEmpty()) {
            throw new EmptyStackException("Insufficient operands for subtraction.");
        }
        else if (stack.size() < 2){
            Complex num = stack.removeFirst();
            stack.addFirst(new Complex(num.getRealPart() - num.getRealPart(),
                    num.getJPart() - num.getJPart()));
        }
        else {
            Complex num2 = stack.removeFirst();
            Complex num1 = stack.removeFirst();
            stack.addFirst(new Complex(num1.getRealPart() - num2.getRealPart(), 
                    num1.getJPart() - num2.getJPart()));
        }    
    }

    // Esegue l'operazione di moltiplicazione
    public void times() {
        if (stack.isEmpty()) {
            throw new EmptyStackException("Insufficient operands for multiplication.");
        }
        else if (stack.size() < 2){
            Complex num = stack.removeFirst();
            stack.addFirst(new Complex(
                num.getRealPart() * num.getRealPart() - num.getJPart() * num.getJPart(),
                num.getRealPart() * num.getJPart() + num.getJPart() * num.getRealPart()
            ));
        }
        else {
            Complex num2 = stack.removeFirst();
            Complex num1 = stack.removeFirst();
            stack.addFirst(new Complex(
                    num1.getRealPart() * num2.getRealPart() - num1.getJPart() * num2.getJPart(),
                    num1.getRealPart() * num2.getJPart() + num1.getJPart() * num2.getRealPart()
            ));
        }
    }

    // Esegue l'operazione di divisione
    public void division() {
         if (stack.isEmpty()) {
            throw new EmptyStackException("Insufficient operands for division.");
        }
        else if (stack.size() < 2){
            Complex num = stack.removeFirst();
            stack.addFirst(new Complex(1.0,0.0));
        }
        else{
        Complex num1 = stack.removeFirst();
        Complex num2 = stack.removeFirst();
        if(num2.isZero()){
            throw new ArithmeticException("Divided by 0, ERROR");
        }
        else{
        
        double denominator = num2.getRealPart() * num2.getRealPart() + num2.getJPart() * num2.getJPart();

        stack.addFirst(new Complex(
                (num1.getRealPart() * num2.getRealPart() + num1.getJPart() * num2.getJPart()) / denominator,
                (num1.getJPart() * num2.getRealPart() - num1.getRealPart() * num2.getJPart()) / denominator
        ));
            }
        }
    }

    // Esegue l'operazione di radice quadrata
    public void sqrt() {
        if (stack.isEmpty()) {
            throw new EmptyStackException("Insufficient operands for square root.");
        }
        else{

        Complex num = stack.pop();
        double magnitude = Math.sqrt(num.getRealPart() * num.getRealPart() + num.getJPart() * num.getJPart());
        double phase = Math.atan2(num.getJPart(), num.getRealPart()) / 2.0;

        stack.push(new Complex(
                Math.sqrt(magnitude) * Math.cos(phase),
                Math.sqrt(magnitude) * Math.sin(phase)
        ));
        }
    }

    // Esegue l'operazione di cambio segno
    public void reverse() {
        if (stack.isEmpty()) {
            throw new EmptyStackException("Insufficient operands for sign reversal.");
        }
        else{
        Complex num = stack.pop();
        stack.push(new Complex(Double.parseDouble("-" +num.getRealPart()),Double.parseDouble("-" + num.getJPart())));
        }
    }
}