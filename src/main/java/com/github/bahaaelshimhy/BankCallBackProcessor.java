package com.github.bahaaelshimhy;

import org.springframework.stereotype.Service;

@Service
public class BankCallBackProcessor implements  CallBackProcessor{

    @Override
    public String handle(Message message) {
        return "bank";
    }
}
