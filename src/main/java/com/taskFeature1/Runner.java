package com.taskFeature1;

import com.google.gson.Gson;

public class Runner {
    public static void main(String[] args) {
        User user = new User("Alice", 30);
        System.out.println(user); // Java Object

        //Serialization : Java Object to JSON
        Gson gson = new Gson();
        String json = gson.toJson(user);
        System.out.println("Serialization ----> JSON String:" + json); // JSON String

        //Deserialization : JSON to Java Object
        User deserializedUser = gson.fromJson(json, User.class);
        System.out.println("Deserialization ----> Java Object:" + deserializedUser); // Java Object


    }
}
