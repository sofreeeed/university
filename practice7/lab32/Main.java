package ru.mirea.practice7.lab32;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc =  new Scanner(System.in);
        try{
            int num = sc.nextInt();
            int[] mas = new int[num];
            int[] nap = new int[num];
            for(int i=1;i-1<mas.length;i++){
                mas[i-1] = i;
                nap[i-1] = -1;
            }

            int count=0;

            System.out.print(count+++" ");
            for(int i=0;i<num;i++){
                System.out.print(mas[i]);
            }
            System.out.println();

            while(true){
                int maxInd=-1;
                int maxValue=-1;

                for(int i=0; i<num;i++){
                    int nextInd = i + nap[i];
                    if((nextInd)>=0&&(nextInd)<num &&mas[i]>mas[nextInd]){
                        maxValue = mas[i];
                        maxInd=i;
                    }
                }

                if(maxInd==-1){
                    break;
                }

                int swapInd = maxInd + nap[maxInd];
                int tempMas = mas[maxInd];
                mas[maxInd] = mas[swapInd];
                mas[swapInd] = tempMas;

                int tempNap = nap[maxInd];
                nap[maxInd] = nap[swapInd];
                nap[swapInd] = tempNap;

                for(int i=0; i<num;i++) {
                    if (mas[i] > maxValue){
                        nap[i] = -nap[i];
                    }
                }
                System.out.print(count+++" ");
                for(int i=0;i<num;i++){
                    System.out.print(mas[i]);
                }
                System.out.println();
            }
        }catch (Exception e){
            System.out.println("Введено не целочисленное число");
        }
    }
}
