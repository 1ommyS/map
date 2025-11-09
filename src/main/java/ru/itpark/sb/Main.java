package ru.itpark.sb;

import java.util.HashMap;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        HashMap<String, String> hashMap = new HashMap<>();

        hashMap.put("key", "value");
        String val = hashMap.get("key");
        System.out.println(val);
        hashMap.put("key", "alisa");
        System.out.println(
                hashMap.get("key")
        );
        hashMap.put("dsadsa", "key");
        hashMap.put("cxzcxzczx", "kkkk");

        for (Map.Entry<String, String> entry : hashMap.entrySet()) {
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }

        for (String key : hashMap.keySet()) {
            System.out.println("Key is " + key);
        }

        for (String value : hashMap.values()) {
            System.out.println("Value is " + value);
        }
    }
}