package com.huyhuynh.spring_core_demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    // define field for dependency
    private Coach myCoach;

    // define constructor for dependency Injection
    public DemoController(Coach myCoach) {
        this.myCoach = myCoach;
    }

    @GetMapping("/getDailyWorkout")
    public String getDailyWorkout() {
        return myCoach.getDailyWorkout();
    }

}
