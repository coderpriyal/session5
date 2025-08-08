package com.entity;
import com.entity.MathOperation;

public class Math {


    public int executeOperation(int a, int b, MathOperation operation) {

        return operation.operate(a, b);
    }
}
