public class Polynomial {
    double[] coefficients;

    public Polynomial() {
        this.coefficients = new double[1];
        this.coefficients[0] = 0.0;
    }

    public Polynomial(double[] array) {
        this.coefficients = new double[array.length];
        for (int i = 0; i < array.length; i++) {
            this.coefficients[i] = array[i];
        }
    }

    public Polynomial add(Polynomial poly) {
        int maxLength = Math.max(poly.coefficients.length, this.coefficients.length);
        double[] newCoefficients = new double[maxLength];
        
        for (int i = 0; i < maxLength; i++) {
            double a,b;
            
            if (i >= this.coefficients.length) {
                a = 0.0;
            } else {
                a = this.coefficients[i];
            }

            if (i >= poly.coefficients.length) {
                b = 0.0;
            } else {
                b = poly.coefficients[i];
            }
            
            newCoefficients[i] = a + b;
        }

        Polynomial newPolynomial = new Polynomial(newCoefficients);

        return newPolynomial;
    }

    public double evaluate(double arg) {
        double result = 0.0;
        for (int i = 0; i < this.coefficients.length; i++) {
            result += this.coefficients[i]*(Math.pow(arg, i));
        }
        return result;
    }

    public boolean hasRoot(double arg) {
        return this.evaluate(arg) == 0.0;
    }
}
