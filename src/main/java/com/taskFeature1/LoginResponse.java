package com.taskFeature1;

public class LoginResponse {

    private String message;
    private Data data;

    // Constructors
    public LoginResponse() {
        // Default constructor for deserialization
    }

    public LoginResponse(String message, Data data) {
        super();
        this.message = message;
        this.data = data;
    }

    // Getters and Setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Data getData() {
        return data;
    }

    public void setData(Data data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "LoginResponsePayload[message=" + message + ", data=" + data + "]";
    }


}
