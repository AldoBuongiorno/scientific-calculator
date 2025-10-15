package fxmlprove;

import fxmlprove.Exceptions.EmptyStackException;
import java.util.Deque;
import java.util.LinkedList;
import java.util.NoSuchElementException;

public class Stack {
    
     private Deque<Complex> stack;
   
     
    public Stack(Deque<Complex> stack) {
        this.stack = stack;
    }

  
    public void clear() {
        if(stack.isEmpty()){
              throw new EmptyStackException("Errore, premere AC ");
        }
        stack.clear();
    }

    public void drop() {
        if(stack.isEmpty()){
              throw new EmptyStackException("Errore, premere AC ");
        }
        stack.removeFirst();
    }

    public void dup() {
        if(stack.isEmpty()){
            stack.addFirst(new Complex(0.0,0.0));
            stack.addFirst(new Complex(0.0,0.0));
        } else {
        Complex num1 = stack.pollFirst();       //poll non lancia l'eccezione a differenza di remove(decidere quale usare)

        stack.addFirst(num1);
        stack.addFirst(num1);
        }
    }
    
    public void swap() {
        if(stack.isEmpty()){
            stack.addFirst(new Complex(0.0,0.0));
            stack.addFirst(new Complex(0.0,0.0));
            
        } else if(stack.size()==1){
            
            stack.addFirst(new Complex(0.0,0.0));           
                 
        } else {
            Complex num1 = stack.removeFirst();
            Complex num2 = stack.removeFirst();

            stack.addFirst(num1);
            stack.addFirst(num2);
        }
    }

    public void over() {
         if(stack.isEmpty()){
            stack.addFirst(new Complex(0.0,0.0));
            stack.addFirst(new Complex(0.0,0.0));
            
         } else if(stack.size()==1) { 
            Complex num1 = stack.removeFirst();
            
            stack.addFirst(new Complex(0.0,0.0));  
            stack.addFirst(num1);
            stack.addFirst(new Complex(0.0,0.0));
            
            } else {
            Complex op1 = stack.removeFirst();
            Complex op2 = stack.removeFirst();

            stack.addFirst(op2);
            stack.addFirst(op1);
            stack.addFirst(op2);
        }
    }

}