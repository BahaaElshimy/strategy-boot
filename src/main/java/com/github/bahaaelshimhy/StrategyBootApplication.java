package com.github.bahaaelshimhy;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class StrategyBootApplication {

  public static void main(String[] args) {
    SpringApplication.run(StrategyBootApplication.class, args);
  }


  @RestController
  @RequiredArgsConstructor
    class HelloController {


      private final CallBackFactory callBackFactory;

      @GetMapping
      public ResponseEntity<String> get(Message<Data> message){
          System.out.println("Hello World!");

          String handle = callBackFactory.getProcessor(message.getEventType()).handle(message);

          return ResponseEntity.ok("hello");
      }

  }
}
