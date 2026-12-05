package com.taskFeature1;

public class Data {
    private String token;

    public Data() {
        // Default constructor for deserialization
    }

    public Data(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    @Override
    public String toString() {
        return "Data[token=" + token + "]";
    }
}
