import java.util.ArrayList;
import java.io.File;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Polynomial {
    private double[] coefficient;
    private int[] exponent;

    public Polynomial(){
        this.coefficient = new double[] {0};
        this.exponent = new int[] {0};
    }

    public Polynomial(double[] c, int[] e){
        this.coefficient = c;
        this.exponent = e;
    }

        public Polynomial(File file) throws FileNotFoundException{
            Scanner scanner = new Scanner(file);
            String line = "";
            if(scanner.hasNextLine()){
                line = scanner.nextLine();
            }
            scanner.close();

            line = line.trim();
            if(line.isEmpty()){
                this.coefficient = new double[]{0};
                this.exponent = new int[]{0};
                return;
            }

            line = line.replace("-", "+-");
            if (line.startsWith("+")) {
                line = line.substring(1);
            }
            String[] terms = line.split("\\+");

            Polynomial add = new Polynomial();
            for(int i = 0; i < terms.length; i++){
                String temp = terms[i];
                int pos = temp.indexOf("x");
                double co;
                int exp;

                if(pos == -1){
                    co = Double.parseDouble(temp);
                    exp = 0;
                } else {
                    String cot = temp.substring(0, pos);
                    String expt = "";
                    if(pos + 1 < temp.length()){
                        expt = temp.substring(pos + 1);
                    }

                    if(cot.isEmpty() || cot.equals("+")){
                        co = 1.0;
                    } else if (cot.equals("-")){
                        co = -1.0;
                    } else {
                        co = Double.parseDouble(cot);
                    }

                    if(expt.isEmpty()){
                        exp = 1;
                    } else {
                        exp = Integer.parseInt(expt);
                    }

                }
                double[] oneCoeff = new double[]{co};
                int[] oneExp = new int[]{exp};
                Polynomial oneTerm = new Polynomial(oneCoeff, oneExp);
                add = add.add(oneTerm);
            }
            coefficient = add.coefficient;
            exponent = add.exponent;
        }


    public Polynomial add(Polynomial p){
        ArrayList<Double> resultCo = new ArrayList<>();
        ArrayList<Integer> resultExp = new ArrayList<>();

        int i = 0, j = 0;

        while(i < this.exponent.length || j < p.exponent.length){
            if (i >= exponent.length){
                resultCo.add(p.coefficient[j]);
                resultExp.add(p.exponent[j]);
                j++;
            }
            else if(j >= p.exponent.length){
                resultCo.add(coefficient[i]);
                resultExp.add(exponent[i]);
                i++;
            }

            else if(exponent[i] == p.exponent[j]){
                    double sum = coefficient[i] + p.coefficient[j];
                    if(sum != 0){
                        resultCo.add(sum);
                        resultExp.add(exponent[i]);
                    }
                    i++;
                    j++;
            }
            else if(exponent[i] > p.exponent[j]){
                resultCo.add(coefficient[i]);
                resultExp.add(exponent[i]);
                i++;
            }
            else {
                resultCo.add(p.coefficient[j]);
                resultExp.add(p.exponent[j]);
                j++;

            }
        }

        double[] coeff = new double[resultCo.size()];
        int[] expo = new int[resultExp.size()];

        for(i = 0; i < resultCo.size(); i++){
            coeff[i] = resultCo.get(i);
            expo[i] = resultExp.get(i);

        }
        return new Polynomial(coeff, expo);
    }

    public double evaluate(double x){
        double result = 0.0;
        for(int i = 0; i < coefficient.length; i++){
            result += coefficient[i]*(Math.pow(x, exponent[i]));
        }
        return result;
    }

    public boolean hasRoot(double x){
        return evaluate(x) == 0.0;
    }

    public Polynomial multiply(Polynomial p){
        Polynomial result = new Polynomial();

        for(int i = 0; i < coefficient.length; i++){
            double coeff = coefficient[i];
            int expo = exponent[i];
            double[] newcoeff = new double[p.coefficient.length];
            int[] newexpo = new int[p.exponent.length];
            for(int j = 0; j < p.coefficient.length; j++){
                newcoeff[j] = coeff * p.coefficient[j];
                newexpo[j] = expo + p.exponent[j];

            }
            result = result.add(new Polynomial(newcoeff, newexpo));

        }
        return result;
    }
    public void saveToFile(String fileName) throws IOException {
        String text = "";
        boolean first = true;

        for(int i = 0;i < coefficient.length; i++){
            double co = coefficient[i];
            int exp = exponent[i];

            if(co == 0.0) continue;

            if(first){
                if(co<0){
                    text += "-";
                }
            } else {
                if(co<0) {
                    text += "-";
                } else {
                    text += "+";
                }

            }

            double abs = Math.abs(co);

            if(exp == 0){
                text += Double.toString(abs);
            } else {
                if(abs != 1.0){
                    text += Double.toString(abs);
                }
                text += "x";
                if(exp != 1){
                    text += Integer.toString(exp);
                }
            }
            first = false;
        }

        if(text.isEmpty()) text = "0";

        FileWriter fw = new FileWriter(fileName);
        fw.write(text);
        fw.close();

    }
}
