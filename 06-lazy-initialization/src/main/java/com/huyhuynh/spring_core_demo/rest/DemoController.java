package com.huyhuynh.spring_core_demo.rest;

import com.huyhuynh.spring_core_demo.common.Coach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    // define field for dependency
    private Coach myCoach;

    @Autowired
    public void setMyCoach(@Qualifier("cricketCoach") Coach myCoach) {
        System.out.println("Constructor: " + getClass().getSimpleName());
        this.myCoach = myCoach;
    }

    @GetMapping("/getdailyworkout")
    public String getDailyWorkout() {
        return myCoach.getDailyWorkout();
    }

}
