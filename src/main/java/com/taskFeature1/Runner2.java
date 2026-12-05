package com.taskFeature1;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Runner2 {
    public static void main(String[] args) throws JsonProcessingException {
        User user = new User("Alice", 30);
        System.out.println(user); // Java Object

        //Serialization : Java Object to JSON
        ObjectMapper objectMapper = new ObjectMapper();
        String data = objectMapper.writeValueAsString(user);
        System.out.println("Serialization ----> JSON String:" + data); // JSON String
        String prettyPrintedData = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(user);
        System.out.println("Pretty Printed JSON:" + prettyPrintedData);

        //Deserialization : JSON to Java Object
        String jsonString = "{\"name\":\"Alice\",\"age\":30}";
        User deserializedUser = objectMapper.readValue(jsonString, User.class);
        System.out.println("Deserialized User: " + deserializedUser);


    }
}
