package com.capstoneProject.grads.entity;

import lombok.Getter;

@Getter
public enum LetterStatus {
    not_requested("Not Requested"),
    requested("Requested"),
    received("Received");

    private final String label;

    LetterStatus(String label){
        this.label = label;
    }

    //not_requested -> requested -> received -> not_requested
    public LetterStatus next(){
        LetterStatus [] all = values();
        return all[(ordinal() + 1) % all.length];
    }
}
