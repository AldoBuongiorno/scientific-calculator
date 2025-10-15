package scientificcalculator;

import scientificcalculator.Complex;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;

import java.util.Deque;
import java.util.LinkedList;

public class FXMLController {
    private Deque<Complex> stack;
    private Parser parser;

    @FXML
    private Button sendButton;

    @FXML
    private TextArea inputArea;

    @FXML
    private TextArea stackArea;

    public FXMLController() {
        this.stack = new LinkedList<>();
        this.parser = new Parser(stack, new VarMap(stack));
    }

    @FXML
    private void initialize() {
        // Inizializzazioni, se necessarie
    }

    @FXML
    private void handleSendButtonAction(ActionEvent event) {
        String input = inputArea.getText();
        try {
            parser.checker(input);
            parser.parse(input);
            updateStackArea();
        } catch (RuntimeException e) {
            // Gestione degli errori, puoi visualizzare il messaggio nell'interfaccia utente
            e.printStackTrace();
        }
        inputArea.clear();
    }

    @FXML
    private void handleNumberPressedAction(ActionEvent event) {
        String buttonText = ((Button) event.getSource()).getText();
        inputArea.appendText(buttonText);
    }

    @FXML
    private void handlePointAction(ActionEvent event) {
        inputArea.appendText(".");
    }

    @FXML
    private void handleCmplxAction(ActionEvent event) {
    String input = inputArea.getText();
    if (input.isEmpty() || input.endsWith("+") || input.endsWith("-")) {
        inputArea.appendText("0+");
    } else if (input.endsWith("*") || input.endsWith("/")) {
        // Ignora la parte immaginaria per moltiplicazione e divisione
    } else {
        inputArea.appendText("+");
    }
}

    @FXML
    private void handleAddAction(ActionEvent event) {
        inputArea.appendText("+");
    }

    @FXML
    private void handleSubAction(ActionEvent event) {
        inputArea.appendText("-");
    }

    @FXML
    private void handleTimesAction(ActionEvent event) {
        inputArea.appendText("*");
    }

    @FXML
    private void handleDivisionAction(ActionEvent event) {
        inputArea.appendText("/");
    }

    @FXML
    private void handleSqrtAction(ActionEvent event) {
        inputArea.appendText("sqrt");
    }

    @FXML
    private void handleReverseAction(ActionEvent event) {
        inputArea.appendText("+-");
    }

    @FXML
    private void handleClearAction(ActionEvent event) {
        stack.clear();
        updateStackArea();
    }

    @FXML
    private void handleDropAction(ActionEvent event) {
        if (!stack.isEmpty()) {
            stack.pop();
            updateStackArea();
        }
    }

    @FXML
    private void handleSwapAction(ActionEvent event) {
        if (stack.size() >= 2) {
            Complex top = stack.pop();
            Complex second = stack.pop();
            stack.push(top);
            stack.push(second);
            updateStackArea();
        }
    }

    @FXML
    private void handleDupAction(ActionEvent event) {
        if (!stack.isEmpty()) {
            Complex top = stack.peek();
            stack.push(new Complex(top.getRealPart(), top.getJPart()));
            updateStackArea();
        }
    }

    @FXML
    private void handleOverAction(ActionEvent event) {
        if (stack.size() >= 2) {
            Complex second = stack.pop();
            Complex top = stack.peek();
            stack.push(second);
            stack.push(new Complex(top.getRealPart(), top.getJPart()));
            updateStackArea();
        }
    }

    @FXML
    private void handleStackToVarAction(ActionEvent event) {
        char variableName = 'a';
        for (Complex num : stack) {
            parser.getVariable().addVar(variableName++, num);
            if (variableName > 'z') {
                break;
            }
        }
        stack.clear();
        updateStackArea();
    }

    @FXML
    private void handleVarToStackAction(ActionEvent event) {
        parser.getVariable().varToStack();
        updateStackArea();
    }

    @FXML
    private void handleAddVarAction(ActionEvent event) {
        String buttonText = ((Button) event.getSource()).getText();
        char variableName = buttonText.charAt(0);
        Complex top = stack.isEmpty() ? new Complex(0, 0) : stack.pop();
        parser.getVariable().addVar(variableName, top);
        updateStackArea();
    }

    @FXML
    private void handleSubVarAction(ActionEvent event) {
        String buttonText = ((Button) event.getSource()).getText();
        char variableName = buttonText.charAt(0);
        Complex top = stack.isEmpty() ? new Complex(0, 0) : stack.pop();
        parser.getVariable().subVar(variableName, top);
        updateStackArea();
    }

    @FXML
    private void handleDeleteAction(ActionEvent event) {
        // Completare
    }

    @FXML
     void handleAcAction(ActionEvent event) {
        // Completare
    }

    @FXML
    private void handleLettersAction(ActionEvent event) {
        String buttonText = ((Button) event.getSource()).getText();
        inputArea.appendText(buttonText);
    }

    @FXML
    private void handleEnterAction(ActionEvent event) {
        String input = inputArea.getText();
        try {
            parser.checker(input);
            parser.parse(input);
            updateStackArea();
        } catch (RuntimeException e) {
            // Gestione degli errori, puoi visualizzare il messaggio nell'interfaccia utente
            e.printStackTrace();
        }
        inputArea.clear();
    }

    @FXML
    private void handleLetterPressedAction(ActionEvent event) {
        String buttonText = ((Button) event.getSource()).getText();
        inputArea.appendText(buttonText);
    }

    @FXML
    private void handleNumbersAction(ActionEvent event) {
        String buttonText = ((Button) event.getSource()).getText();
        inputArea.appendText(buttonText);
    }

    private void updateStackArea() {
        stackArea.clear();
        for (Complex num : stack) {
            stackArea.appendText(num.toString() + "\n");
        }
    }
}

