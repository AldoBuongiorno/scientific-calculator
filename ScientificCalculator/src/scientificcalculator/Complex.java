package scientificcalculator;

public class Complex {
    private double realPart;
    private double jPart;

    public Complex(double realPart, double jPart) {
        this.realPart = realPart;
        this.jPart = jPart;
    }

    public double getRealPart() {
        return realPart;
    }

    public double getJPart() {
        return jPart;
    }

    // Restituisce la rappresentazione stringa del numero complesso
    @Override
    public String toString() {
        if (jPart >= 0) {
            return String.format("%.2f+%.2fj", realPart, jPart);
        } else {
            return String.format("%.2f%.2fj", realPart, jPart);
        }
    }
    
    public boolean isZero(){
        return this.getRealPart() == 0 && this.getJPart() == 0;
    }
}
