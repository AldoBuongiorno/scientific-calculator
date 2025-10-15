package scientificcalculator;

import scientificcalculator.Complex;
import scientificcalculator.Exceptions.VarException;
import java.util.HashMap;
import java.util.Deque;

public class VarMap {
    private HashMap<Character, Complex> variable;
    private Deque<Complex> stack;

    public VarMap(Deque<Complex> stack) {
        this.variable = new HashMap<>();
        this.stack = stack;
    }

    public HashMap<Character, Complex> getVariable() {
        return variable;
    }

    public void setVariable(HashMap<Character, Complex> variable) {
        this.variable = variable;
    }

    public Deque<Complex> getStack() {
        return stack;
    }

    public void setStack(Deque<Complex> stack) {
        this.stack = stack;
    }

    // Trasferisce gli elementi dello stack alle variabili
    public void stackToVar() {
        char variableName = 'a';
        for (Complex num : stack) {
            variable.put(variableName++, num);
            if (variableName > 'z') {
                break; // Utilizza solo le lettere da 'a' a 'z'
            }
        }
        stack.clear();
    }

    // Trasferisce i valori delle variabili allo stack
    public void varToStack() {
        for (char variableName : variable.keySet()) {
            stack.push(variable.get(variableName));
        }
    }

    // Aggiunge una variabile
    public void addVar(char variableName, Complex num) {
        if (variable.containsKey(variableName)) {
            throw new VarException("Variable " + variableName + " already exists.");
        }
        variable.put(variableName, num);
    }

    // Sottrae un valore da una variabile
    public void subVar(char variableName, Complex num) {
        if (!variable.containsKey(variableName)) {
            throw new VarException("Variable " + variableName + " does not exist.");
        }
        Complex current = variable.get(variableName);
        variable.put(variableName, new Complex(current.getRealPart() - num.getRealPart(), current.getJPart() - num.getJPart()));
    }
}
