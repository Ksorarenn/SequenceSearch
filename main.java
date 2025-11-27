//2 вариант
//Задача:
//В последовательности неотрицательных чётных целых чисел не превышающих 10000,
//размером 1000 элементов найти число R удовлетворяющие следующим условиям:
//R минимально
//R кратно 21
//R произведение 2х различных элементов последовательности
//если такого числа нет вывести -1 за 1 проход

import java.lang.reflect.Array;
import java.util.*;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        int[] A = new int[1000];
        for (int i = 0; i < 1_000; i++) {
            A[i] = ((int) (Math.random() * 10_001));
        }
        int min = -1;
        int min_21 = -1;
        int min_3 = -1;
        int min_7 = -1;

        for (int i = 0; i < 1_000 - 1; i++) {
            if (A[i] % 21 == 0 && min_21 > A[i] || min_21 == -1) {
                min_21 = A[i];
            }
            else if (A[i] % 3 == 0 && min_3 > A[i] || min_3 == -1) {
                min_3 = A[i];
            }
            else if(A[i] % 7 == 0&&min_7 > A[i] || min_7 == -1){
                min_7 = A[i];
            }
            if(min < A[i]){
                min = A[i];
            }

        }
        System.out.println(min +" "+ min_7+ " "+ min_3+ " " + min_21);
        int R1 = min_21*min;
        int R2 = min_3*min_7;
        int last = Math.min(R2, R1);
        if(!IntStream.of(A).anyMatch(x -> x == last)){
            System.out.println(-1);
        }
        else {
            System.out.println(last);
        }
    }}

