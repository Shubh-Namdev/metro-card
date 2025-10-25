package com.geektrust.metrocard.service;

import com.geektrust.metrocard.model.MetroCard;
import com.geektrust.metrocard.model.PassengerType;
import com.geektrust.metrocard.model.Station;
import com.geektrust.metrocard.summary.StationSummary;

public interface CheckInService {
    
    void checkIn(MetroCard card, PassengerType type, Station station);
    StationSummary getStationSummary(Station station);
}
