package com.github.bahaaelshimhy;

import org.springframework.stereotype.Service;

@Service
public class AccountCallBackProcessor implements  CallBackProcessor{

    @Override
    public String handle(Message message) {
        return "account";
    }
}
