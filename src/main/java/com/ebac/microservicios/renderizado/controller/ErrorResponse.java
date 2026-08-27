package com.ebac.microservicios.renderizado.controller;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;


public class ErrorResponse implements Response{

    private List<String> messages;

    public ErrorResponse(List<String> messages) {
        this.messages = messages;
    }

    public ErrorResponse() {
        this.messages = new ArrayList<>();
    }

    public List<String> getMessages() {
        return messages;
    }

    public void setMessages(List<String> messages) {
        this.messages = messages;
    }

    public void addMessages(String message){
        this.messages.add(message);
    }
}
