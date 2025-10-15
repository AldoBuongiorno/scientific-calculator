package scientificcalculator;

import scientificcalculator.Complex;
import scientificcalculator.Exceptions.InputException;
import java.util.Deque;

public class Parser {
    private Deque<Complex> buffer;
    private VarMap variable;
    private Operation operation;

    public Parser(Deque<Complex> stack, VarMap varMap) {
        this.buffer = stack;
        this.variable = varMap;
        this.operation = new Operation(stack);
    }

    public Deque<Complex> getBuffer() {
        return buffer;
    }

    public void setBuffer(Deque<Complex> buffer) {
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
   public void parse(String input) {
       // Completare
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


