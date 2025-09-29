import java.io.*;

public class Polynomial {
    double[] nonZeroCoefficients;
    int[] coefficients;
    double epsilon = 1e-10;

    public Polynomial() {
        this.nonZeroCoefficients = new double[1];
        this.nonZeroCoefficients[0] = 0.0;

        this.coefficients = new int[1];
        this.coefficients[0] = 0;
    }

    public Polynomial(double[] array) {
        int maxValue = 0;
        for (int i = 0; i < array.length; i++) {
            if (Math.abs(array[i]) > epsilon) maxValue++;
        }
        this.nonZeroCoefficients = new double[maxValue];
        this.coefficients = new int[maxValue];
        int idx = 0;
        for (int i = 0; i < array.length; i++) {
            if (Math.abs(array[i]) <= epsilon) continue;
            this.nonZeroCoefficients[idx] = array[i];
            this.coefficients[idx] = i;
            idx++;
        }
    }

    public Polynomial add(Polynomial poly) {
        int maxValue = Math.max(
            this.coefficients[this.coefficients.length - 1],
            poly.coefficients[poly.coefficients.length - 1]
        );
        double[] arr = new double[maxValue + 1];
        for (int i = 0; i < poly.coefficients.length; i++) arr[poly.coefficients[i]] += poly.nonZeroCoefficients[i];
        for (int i = 0; i < this.coefficients.length; i++) arr[this.coefficients[i]] += this.nonZeroCoefficients[i];
        
        Polynomial newPolynomial = new Polynomial(arr);
        return newPolynomial;
    }

    public double evaluate(double arg) {
        double result = 0.0;
        for (int i = 0; i < this.nonZeroCoefficients.length; i++) {
            result += this.nonZeroCoefficients[i]*(Math.pow(arg, this.coefficients[i]));
        }
        return result;
    }

    public boolean hasRoot(double arg) {
        return Math.abs(this.evaluate(arg)) <= epsilon;
    }

    public Polynomial multiply(Polynomial poly) {
        int maxCoeff = poly.coefficients[poly.coefficients.length - 1] + this.coefficients[this.coefficients.length - 1];

        double[] arr = new double[maxCoeff + 1];
        Polynomial returnPoly = new Polynomial(arr);

        for (int i = 0; i < poly.coefficients.length; i++) {
            double[] temp = new double[maxCoeff + 1];
            for (int j = 0; j < this.coefficients.length; j++) {
                int idx = this.coefficients[j] + poly.coefficients[i];
                temp[idx] = this.nonZeroCoefficients[j]*poly.nonZeroCoefficients[i];
            }
            Polynomial tempPoly = new Polynomial(temp);
            returnPoly = returnPoly.add(tempPoly);
        }

        return returnPoly;
    }

    public Polynomial(File file) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(file));
        String line = br.readLine().trim();
        br.close();

        line = line.replace("-", "+-");
        String[] terms = line.split("\\+");

        int maxExp = 0;
        for (String term : terms) {
            if (term.isEmpty()) continue;
            int exp;
            if (term.contains("x")) {
                String[] parts = term.split("x");
                if (parts.length == 1 || parts[1].equals("")) {
                    exp = 1;
                } else {
                    exp = Integer.parseInt(parts[1]);
                }
            } else {
                exp = 0;
            }
            maxExp = Math.max(maxExp, exp);
        }

        double[] arr = new double[maxExp + 1];
        for (String term : terms) {
            if (term.isEmpty()) continue;

            double coeff;
            int exp;

            if (term.contains("x")) {
                String[] parts = term.split("x");

                if (parts[0].equals("") || parts[0].equals("+")) {
                     coeff = 1.0;
                } else if (parts[0].equals("-")) {
                    coeff = -1.0;
                } else {
                    coeff = Double.parseDouble(parts[0]);
                }

                if (parts.length == 1 || parts[1].equals("")) exp = 1;
                else exp = Integer.parseInt(parts[1]);
            } else {
                coeff = Double.parseDouble(term);
                exp = 0;
            }

            arr[exp] += coeff;
        }

        Polynomial tmp = new Polynomial(arr);
        this.nonZeroCoefficients = tmp.nonZeroCoefficients;
        this.coefficients = tmp.coefficients;
    }

    public void saveToFile(String filename) throws IOException {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < coefficients.length; i++) {
            double coeff = nonZeroCoefficients[i];
            int exp = coefficients[i];

            if (i > 0 && coeff >= 0) sb.append("+");

            if (exp == 0) {
                sb.append(coeff);
            } else {
                if (coeff == 1.0) sb.append("x");
                else if (coeff == -1.0) sb.append("-x");
                else sb.append(coeff).append("x");

                if (exp != 1) sb.append(exp);
            }
        }

        BufferedWriter bw = new BufferedWriter(new FileWriter(filename));
        bw.write(sb.toString());
        bw.close();
    }
}
