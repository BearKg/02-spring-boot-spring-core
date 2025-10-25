package com.huyhuynh.spring_core_demo.rest;

import com.huyhuynh.spring_core_demo.common.Coach;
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

    @GetMapping("/getdailyworkout")
    public String getDailyWorkout() {
        return myCoach.getDailyWorkout();
    }

}
