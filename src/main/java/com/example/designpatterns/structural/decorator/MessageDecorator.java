package com.example.designpatterns.structural.decorator;

public abstract class MessageDecorator implements MessageService {
    protected final MessageService inner;

    protected MessageDecorator(MessageService inner) {
        if (inner == null) throw new IllegalArgumentException("inner service required");
        this.inner = inner;
    }
}
