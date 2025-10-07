package com.org.springbootapi;// API-SERVER/src/main/java/com/org/ApiServerApplication.java 옆에 생성

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello2Controller {

    // 게이트웨이에서 StripPrefix를 사용할 것이므로, 백엔드에서는 /api 접두사 없이 처리
    @GetMapping("/hello2")
    public String sayHello() {
        System.out.println("API 서버에 요청 도착!");
        return "API Server Response: Hello2 from Port 8081!";
    }
}