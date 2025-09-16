public class Polynomial {
    private double[] coefficient;

    public Polynomial(){
        this.coefficient = new double[] {0};
    }

    public Polynomial(double[] c){
        this.coefficient = c;
    }

    public Polynomial add(Polynomial p){
        double[] result = new double[Math.max(coefficient.length,p.coefficient.length)];

        for(int i = 0; i < coefficient.length; i++){
            result[i] += coefficient[i];
        }

        for(int i = 0; i < p.coefficient.length; i++){
            result[i] += p.coefficient[i];
        }

        return new Polynomial(result);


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
