package com.emexo.array;

import lombok.extern.log4j.Log4j2;

@Log4j2
public class Array {
    static void main() {
        Array array = new Array();
        array.array1();
    }

    public void arrayExample(){
        int[][] array = new int[2][2];
        array[0][0] = 10;
        array[0][1] = 20;
        array[1][0] = 20;
        array[1][1] = 20;

       log.info(array[0][0]);
    }

    public void array1(){
        int[][] array = {{10, 20}, {10,20}};
       log.info(array[0][0]);
    }

}
