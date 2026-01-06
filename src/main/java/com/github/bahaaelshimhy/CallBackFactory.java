package com.github.bahaaelshimhy;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class CallBackFactory {

    Map<EventType, CallBackProcessor > processorMap = new HashMap<>();

    public CallBackFactory(BankCallBackProcessor bankCallBackProcessor, AccountCallBackProcessor accountCallBackProcessor, BeneficiaryCallBackProcessor beneficiaryCallBackProcessor) {
        processorMap.put(EventType.NEW_BANK, bankCallBackProcessor);
        processorMap.put(EventType.NEW_ACCOUNT, accountCallBackProcessor);
        processorMap.put(EventType.NEW_BENEFICIARY, beneficiaryCallBackProcessor);
    }

    public CallBackProcessor getProcessor(EventType eventType){
        return processorMap.get(eventType);
    }

}
