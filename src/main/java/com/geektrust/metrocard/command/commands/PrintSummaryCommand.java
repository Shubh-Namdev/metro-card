package com.geektrust.metrocard.command.commands;

import com.geektrust.metrocard.command.ICommand;
import com.geektrust.metrocard.model.Station;
import com.geektrust.metrocard.service.CheckInService;
import com.geektrust.metrocard.summary.StationSummary;

public class PrintSummaryCommand implements ICommand{

    private CheckInService checkInService;

    public PrintSummaryCommand(CheckInService checkInService) {
        this.checkInService = checkInService;
    }

    @Override
    public void invoke(String line) {

        StationSummary central = checkInService.getStationSummary(Station.CENTRAL);
        central.printSummary("CENTRAL");

        StationSummary airport = checkInService.getStationSummary(Station.AIRPORT);
        airport.printSummary("AIRPORT");
        
    }
    
}
