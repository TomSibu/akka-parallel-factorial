package com.example;

class ComputeFactorial {
    public final int number;

    public ComputeFactorial(int number) {
        this.number = number;
    }
}

class FactorialResult {
    public final int number;
    public final long result;

    public FactorialResult(int number, long result) {
        this.number = number;
        this.result = result;
    }
}