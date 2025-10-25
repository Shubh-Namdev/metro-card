package com.geektrust.metrocard.service;

import com.geektrust.metrocard.model.PassengerType;

public class FareCalculator {

    public int getBaseFare(PassengerType type) {
        switch (type) {
            case ADULT: return 200;
            case SENIOR_CITIZEN: return 100;
            case KID: return 50;
            default: return 0;
        }
    }
}
