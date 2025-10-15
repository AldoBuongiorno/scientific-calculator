package fxmlprove;

import java.util.Deque;
import java.util.LinkedList;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.event.ActionEvent;

public class FXMLDocumentController {
    
    private Deque<Complex> stack;
    private Parser parser;
    private ObservableList<Complex> stackobs;

    @FXML
    private Button cancel;

    @FXML
    private Button nine;

    @FXML
    private Button seven;

    @FXML
    private Button delete1;

    @FXML
    private Button three;

    @FXML
    private Button over1;

    @FXML
    private Button zero;

    @FXML
    private Button division;

    @FXML
    private Button drop1;

    @FXML
    private Button sqrt;

    @FXML
    private Button clear1;

    @FXML
    private Button four;

    @FXML
    private Button complex;

    @FXML
    private Label labelVariabili;

    @FXML
    private Button enter;

    @FXML
    private Button subVar;

    @FXML
    private Button five;

    @FXML
    private Button add;

    @FXML
    private TextArea TextStandard;

    @FXML
    private TextArea TextVariabili;

    @FXML
    private Button ac;

    @FXML
    private Button swap;

    @FXML
    private Button dup1;

    @FXML
    private Button drop;

    @FXML
    private Button sub;

    @FXML
    private Button stackToVar;

    @FXML
    private Label labelStandard;

    @FXML
    private Button enter1;

    @FXML
    private Button two;

    @FXML
    private Button delete;

    @FXML
    private Button point;

    @FXML
    private Button times;

    @FXML
    private Button over;

    @FXML
    private Button eightAction;

    @FXML
    private Button a;

    @FXML
    private Button b;

    @FXML
    private Button six;

    @FXML
    private Button c;

    @FXML
    private Button d;

    @FXML
    private Button e;

    @FXML
    private Button f;

    @FXML
    private Button one;

    @FXML
    private Button g;

    @FXML
    private Button clear;

    @FXML
    private Button h;

    @FXML
    private Button i;

    @FXML
    private Button j;

    @FXML
    private Button k;

    @FXML
    private Button reverse;

    @FXML
    private Button l;

    @FXML
    private Button m;

    @FXML
    private Button varToStack;

    @FXML
    private Button n;

    @FXML
    private Button o;

    @FXML
    private Button p;

    @FXML
    private Button addVar;

    @FXML
    private Button q;

    @FXML
    private Button swap1;

    @FXML
    private Button r;

    @FXML
    private Button s;

    @FXML
    private Button t;

    @FXML
    private Button u;

    @FXML
    private Button v;

    @FXML
    private Button w;

    @FXML
    private Button x;

    @FXML
    private Button y;

    @FXML
    private Button z;

    @FXML
    private Button dup;

    @FXML
    private ListView<?> StackStandard;

    @FXML
    void sevenAction(ActionEvent event) {
        TextStandard.setText(TextStandard.getText() + "7");
        
    }

    @FXML
    void eightAction(ActionEvent event) {
        TextStandard.setText(TextStandard.getText() + "8");
    }

    @FXML
    void nineAction(ActionEvent event) {
        TextStandard.setText(TextStandard.getText() + "9");
    }

    @FXML
    void fourAction(ActionEvent event) {
        TextStandard.setText(TextStandard.getText() + "4");
    }

    @FXML
    void fiveAction(ActionEvent event) {
        TextStandard.setText(TextStandard.getText() + "5");
    }

    @FXML
    void sixAction(ActionEvent event) {
        TextStandard.setText(TextStandard.getText() + "6");
    }

    @FXML
    void oneAction(ActionEvent event) {
        TextStandard.setText(TextStandard.getText() + "1");
    }

    @FXML
    void zeroAction(ActionEvent event) {
        TextStandard.setText(TextStandard.getText() + "0");
    }

    @FXML
    void twoAction(ActionEvent event) {
        TextStandard.setText(TextStandard.getText() + "2");
    }

    @FXML
    void threeAction(ActionEvent event) {
        TextStandard.setText(TextStandard.getText() + "3");
    }

    @FXML
    void reverseAction(ActionEvent event) {
        parser.parse(null, "+-");
        labelStandard.setText(stack.getLast().toString());
    }

    @FXML
    void pointAction(ActionEvent event) {
        TextStandard.setText(TextStandard.getText() + ".");
    }

    @FXML
    void divAction(ActionEvent event) {
        parser.parse(null, "/");
        labelStandard.setText(stack.getLast().toString());
    }

    @FXML
    void addAction(ActionEvent event) {
        parser.parse(null, "+");
        labelStandard.setText(stack.getLast().toString());
    }

    @FXML
    void subAction(ActionEvent event) {
        parser.parse(null, "-");
        labelStandard.setText(stack.getLast().toString());
    }

    @FXML
    void timesAction(ActionEvent event) {
        parser.parse(null, "*");
        labelStandard.setText(stack.getLast().toString());
    }

    @FXML
    void delAction(ActionEvent event) {
        String text = TextStandard.getText();
        int index = text.lastIndexOf("");

        if (index != -1) {
            TextStandard.setText(text.substring(0, index-1));
        } else {
            TextStandard.setText("");
        }
    }

    @FXML
    void dropAction(ActionEvent event) {
        parser.parse(null, "drop");
        labelStandard.setText("drop operation:\t" + stack.getLast().toString());
    }

    @FXML
    void sqrtAction(ActionEvent event) {
        parser.parse(null, "sqrt");
        labelStandard.setText(stack.getLast().toString());
    }

    @FXML
    void cmplxAction(ActionEvent event) {

    }

    @FXML
    void dupAction(ActionEvent event) {
        parser.parse(null, "dup");
        labelStandard.setText("dup operation: " + stack.getLast().toString());
    }

    @FXML
    void swapAction(ActionEvent event) {
        parser.parse(null, "swap");
        labelStandard.setText("swap operation: " + stack.getLast().toString());
    }

    @FXML
    void acAction(ActionEvent event) {
        labelStandard.setText("");
        TextStandard.setText("");
    }

    @FXML
    void clearAction(ActionEvent event) {
        parser.parse(null, "clear");
        labelStandard.setText("clear operation: " + stack.getLast().toString());
    }

    @FXML
    void overAction(ActionEvent event) {
        parser.parse(null, "over");
        labelStandard.setText("over operation: " + stack.getLast().toString());
    }

    @FXML
    void enterAction(ActionEvent event) {
        parser.parse(TextStandard.getText(), "numero complesso");
        labelStandard.setText(stack.getFirst().toString());
        TextStandard.setText("");
        stackobs.setAll(stack);
    }

    @FXML
    void aAction(ActionEvent event) {

    }

    @FXML
    void bAction(ActionEvent event) {

    }

    @FXML
    void cAction(ActionEvent event) {

    }

    @FXML
    void gAction(ActionEvent event) {

    }

    @FXML
    void hAction(ActionEvent event) {

    }

    @FXML
    void iAction(ActionEvent event) {

    }

    @FXML
    void mAction(ActionEvent event) {

    }

    @FXML
    void tAction(ActionEvent event) {

    }

    @FXML
    void nAction(ActionEvent event) {

    }

    @FXML
    void oAction(ActionEvent event) {

    }

    @FXML
    void uAction(ActionEvent event) {

    }

    @FXML
    void sAction(ActionEvent event) {

    }

    @FXML
    void dAction(ActionEvent event) {

    }

    @FXML
    void jAction(ActionEvent event) {

    }

    @FXML
    void kAction(ActionEvent event) {

    }

    @FXML
    void eAction(ActionEvent event) {

    }

    @FXML
    void del1Action(ActionEvent event) {

    }

    @FXML
    void fffefe(ActionEvent event) {

    }

    @FXML
    void drop1Action(ActionEvent event) {
        parser.parse(null, "drop");
        labelStandard.setText("drop operation: " + stack.getLast().toString());
    }

    @FXML
    void pAction(ActionEvent event) {

    }

    @FXML
    void vAction(ActionEvent event) {

    }

    @FXML
    void dup1Action(ActionEvent event) {
        parser.parse(null, "dup");
        labelStandard.setText("dup operation: " + stack.getLast().toString());
    }

    @FXML
    void swap1Action(ActionEvent event) {
        parser.parse(null, "swap");
        labelStandard.setText("swap operation: " + stack.getLast().toString());
    }

    @FXML
    void ac1Action(ActionEvent event) {

    }

    @FXML
    void clear1Action(ActionEvent event) {
        parser.parse(null, "clear");
        labelStandard.setText("clear operation: " + stack.getLast().toString());
    }

    @FXML
    void over1Action(ActionEvent event) {
        parser.parse(null, "over");
        labelStandard.setText("over operation: " + stack.getLast().toString());
    }

    @FXML
    void enter1Action(ActionEvent event) {

    }

    @FXML
    void varToStackAction(ActionEvent event) {

    }

    @FXML
    void stackToVarAction(ActionEvent event) {

    }

    @FXML
    void addVarAction(ActionEvent event) {

    }

    @FXML
    void subVarAction(ActionEvent event) {

    }

    @FXML
    void yAction(ActionEvent event) {

    }

    @FXML
    void zAction(ActionEvent event) {

    }

    @FXML
    void qAction(ActionEvent event) {

    }

    @FXML
    void wAction(ActionEvent event) {

    }

    @FXML
    void fAction(ActionEvent event) {

    }

    @FXML
    void lAction(ActionEvent event) {

    }

    @FXML
    void rAction(ActionEvent event) {

    }

    @FXML
    void xAction(ActionEvent event) {

    }
    
    @FXML
    void initialize(){
        this.stack= new LinkedList<>();
        this.parser=new Parser (stack);
        stackobs=FXCollections.observableArrayList();
        StackStandard.getItems().addAll();
    }

}
