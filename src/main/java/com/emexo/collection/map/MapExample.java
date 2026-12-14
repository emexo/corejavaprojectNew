package com.emexo.collection.map;

import lombok.extern.log4j.Log4j2;

import java.util.*;

@Log4j2
public class MapExample {
    public static void main(String[] args) {
        Map<String, String> map = new TreeMap<>();
        map.put("Karnataka", "Bangalore");
        map.put("Tamilnadu", "Chennai");
        map.put("Kerala", "Trivandram");
        map.put("Karnataka", "Bengaluru");

        log.info(map.size());

        map.forEach((k, v) -> log.info("Key:{} and value:{}",k, v));

       /* Set<Map.Entry<String, String>> entrySet = map.entrySet();

        for (Map.Entry<String, String> entry: entrySet){
            log.info("key:{} and value:{}", entry.getKey(), entry.getValue());
        }*/

    }
}
