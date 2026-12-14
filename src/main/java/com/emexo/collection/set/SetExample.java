package com.emexo.collection.set;

import lombok.extern.log4j.Log4j2;

import java.util.*;

@Log4j2
public class SetExample {
    public static void main(String[] args) {

       Set<String> set = new HashSet<>(20, 0.5f);
       set.add("chennai");
       set.add("mumbai");
       set.add("kolkata");
       set.add("kolkata");
       set.add("kolkata");



       log.info(set.size());

       set.forEach(data -> log.info(data));
    }
}
