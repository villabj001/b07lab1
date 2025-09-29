import java.util.ArrayList;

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
                    double sum = coefficient[i] + p.coefficient[j]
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
            }
        }

    }

    public double evaluate(double x){
        double result = 0.0;
        for(int i = 0; i < coefficient.length; i++){
            result += coefficient[i]*(Math.pow(x, i));
        }
        return result;
    }

    public boolean hasRoot(double x){
        return evaluate(x) == 0.0;
    }
}
