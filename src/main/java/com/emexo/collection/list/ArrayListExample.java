package com.emexo.collection.list;

import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Log4j2
public class ArrayListExample {
    static void main() {
        List<String> list2 = new ArrayList<>(20);
        list2.add("Bangalore");
        list2.add( "Chennai");
        list2.add("Mumbai");
        list2.add("AAA");
        list2.add("Kerala");

        Collections.sort(list2, Collections.reverseOrder());

        for(String data: list2){
            log.info(data);
        }
    }
}
