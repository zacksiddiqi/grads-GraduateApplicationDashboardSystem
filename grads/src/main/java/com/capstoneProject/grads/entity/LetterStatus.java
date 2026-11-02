package com.capstoneProject.grads.entity;

public enum LetterStatus {
    not_requested("Not Requested"),
    requested("Requested"),
    received("Received");

    private final String label;

    LetterStatus(String label){
        this.label = label;
    }

    public String getLabel(){
        return label;
    }

    //not_requested -> requested -> received -> not_requested
    public LetterStatus next(){
        LetterStatus [] all = values();
        return all[(ordinal() + 1) % all.length];
    }
}
