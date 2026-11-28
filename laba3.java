package ru.mirea;

public class laba3{
    public static void main(String[] args){
//        double t = 59.82*Math.pow(10,-6);
//        double u = 1.38;
//        double up = 225.43*Math.pow(10,-3);
        double l = Math.pow(10,-3);
        double c = 10*Math.pow(10,-6);
        double T = 144.83*Math.pow(10,-6);
        double f = 1/T;
        double w = 2*Math.PI*f;
        double sigma = 1.4/T;
        double w0 = Math.sqrt(w*w+sigma*sigma);

        double L = 1/(w0*w0*(0.05*c));

        double R = 2*sigma*L;
        System.out.println(R);
        System.out.println(L);
        System.out.println(sigma+" "+w0);
        System.out.println(f+" "+w);
        System.out.printf("%1.7f",2*(Math.sqrt(l/c)));
    }
}
