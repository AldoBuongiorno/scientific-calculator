package fxmlprove;

import fxmlprove.Exceptions.InputException;
import java.util.Deque;

public class Parser {
    private Stack buffer;
    private VarMap variable;
    private Operation operation;

    public Parser(Deque<Complex> stack) {
        this.buffer = new Stack(stack);
        this.variable = new VarMap(stack);
        this.operation = new Operation(stack);
    }

    public Stack getBuffer() {
        return buffer;
    }

    public void setBuffer(Stack buffer) {
        this.buffer = buffer;
    }

    public VarMap getVariable() {
        return variable;
    }

    public void setVariable(VarMap variable) {
        this.variable = variable;
    }

    public Operation getOperation() {
        return operation;
    }

    public void setOperation(Operation operation) {
        this.operation = operation;
    }

    // Verifica se la stringa rappresenta un numero complesso
    public String isComplex(String s) {
        // Verifica la presenza di 'j' nella stringa
        if (s.contains("j")) {
            return s;
        } else {
            // Aggiunge la parte immaginaria '0j' se assente
            return s + "+0j";
        }
    }

    // Estrae la parte reale da una stringa
    public String isRealPart(String s) {
        // Estrae la parte reale prima del carattere '+'
        int index = s.indexOf('+');
        return s.substring(0, index);
    }

    // Estrae la parte immaginaria da una stringa
    public String isJPart(String s) {
        // Estrae la parte immaginaria dopo il carattere '+'
        int index = s.indexOf('+');
        return s.substring(index + 1);
    }

    // Analizza e esegue le operazioni sulla stringa di input
   public void parse(String input, String value) {
       // Completare
       if(value=="numero complesso"){
           double realPart=Double.parseDouble(isRealPart(input));
           double jPart=Double.parseDouble(isJPart(input));
           Complex c= new Complex(realPart, jPart);
           operation.insert(c);
       }
       if(value=="+"){
           operation.add();
       }
       if(value=="*"){
           operation.times();
       }
       if(value=="-"){
           operation.sub();
       }
       if(value=="/"){
           operation.division();
       }
       if(value=="sqrt"){
           operation.sqrt();
       }
       if(value=="+-"){
           operation.reverse();
       }
       if(value=="drop"){
           buffer.drop();
       }
       if(value=="dup"){
           buffer.dup();
       }
       if(value=="swap"){
           buffer.swap();
       }
       if(value=="clear"){
           buffer.clear();
       }
       if(value=="over"){
           buffer.over();
       }
    }

    // Verifica la correttezza della stringa di input
    public void checker(String s) {
          // Verifica che la stringa non sia vuota
        if (s.isEmpty()) {
            throw new InputException("Input cannot be empty.");
        }

        // Verifica che la stringa contenga solo caratteri validi
        if (!s.matches("[a-zA-Z0-9+\\-*/.j]+")) {
            throw new InputException("Invalid characters in input: " + s);
        }
    }
}


