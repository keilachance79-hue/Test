package com.example.carcontroller.model

enum class CarCommand(val payload: String) {
    FORWARD("MOVE:FWD"),
    BACKWARD("MOVE:BWD"),
    LEFT("MOVE:LEFT"),
    RIGHT("MOVE:RIGHT"),
    STOP("MOVE:STOP"),
    HORN("ACT:HORN");
}
