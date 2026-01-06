package com.github.bahaaelshimhy;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Message<T> {

    private EventType eventType;

    private T body;
}
