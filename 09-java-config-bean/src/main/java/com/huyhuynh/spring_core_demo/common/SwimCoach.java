package com.huyhuynh.spring_core_demo.common;


public class SwimCoach implements Coach {

    public SwimCoach() {
        System.out.println("Constructor: " + getClass().getSimpleName());
    }

    @Override
    public String getDailyWorkout() {
        return "Swim 100 meters as a warm up";
    }
}
