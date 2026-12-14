package com.emexo.collection.list;

import lombok.extern.log4j.Log4j2;
import org.apache.commons.collections4.CollectionUtils;

import java.util.*;

@Log4j2
public class Main {
    static void main() {


        Employee employee1 = new Employee();
        employee1.setEmpId(10);
        employee1.setEmpName("Ajay");

        Employee employee2 = new Employee();
        employee2.setEmpId(2);
        employee2.setEmpName("Raj");

        List<Employee> employees = new LinkedList<>();
        employees.add(employee1);
        employees.add(employee2);

        employees.sort(Comparator.comparing(Employee::getEmpId).reversed());

        Collections.sort(employees, Comparator.comparing(Employee::getEmpId).reversed());

        // lambda
        if(CollectionUtils.isNotEmpty(employees)){
            employees.forEach(data -> log.info(data));
        }



    }
}
