package com.emexo.exception;

import lombok.extern.log4j.Log4j2;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

@Log4j2
public class ExceptionExample {
    static void main() throws IOException {
        ExceptionExample example = new ExceptionExample();
         //int output = example.divide(10, 0);
         //log.info("Output :{}", output);
        try {
            example.readFile("/Applications/Projects/CoreJavaRepo/corejavaproject/src/main/resources/inputFile.txt");
        } catch (Exception _){}

        try{
            example.getLicense(10);
        } catch (InvalidAgeException _){}
    }


    public int divide(int input1, int input2){
        int response = 0;
        try {
            response = input1 / input2;
            System.exit(1);
        } catch (ArithmeticException | NullPointerException ex){
            ex.printStackTrace();
        }  catch (Exception _){
            log.error("Exception while divide the number by zero");
        } finally {
            log.info("Finally block");
        }
       log.info("Response:{}", response);
       return response;
    }

    public void readFile(String file) throws IOException {
        FileInputStream inputStream = null;
        try {
            inputStream = new FileInputStream(file);
            int data;

            while ((data = inputStream.read()) != -1) {
                System.out.print((char)data);
            }
        } catch (Exception ex){
            ex.printStackTrace();
        } finally {
            inputStream.close();
        }

    }

    public void readFile2(String file) throws IOException, FileNotFoundException {

        if(file == null){
            throw new FileNotFoundException("File should not be empty");
        }

        try(FileInputStream inputStream = new FileInputStream(file)) {

            int data;

            while ((data = inputStream.read()) != -1) {
                System.out.print((char)data);
            }
        } catch (Exception ex){
            ex.printStackTrace();
        }

    }

    public void getLicense(int age) throws InvalidAgeException{
        if(age <= 18){
            log.error("Invalid age");
            throw new InvalidAgeException("Invalid age");
        }
        log.info("Process the license");
    }
}

