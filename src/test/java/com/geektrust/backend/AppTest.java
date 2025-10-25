package com.geektrust.backend;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import com.geektrust.metrocard.command.ICommand;
import com.geektrust.metrocard.command.commands.CheckINCommand;
import com.geektrust.metrocard.model.*;
import com.geektrust.metrocard.service.BalanceService;
import com.geektrust.metrocard.service.CheckInService;
import com.geektrust.metrocard.service.impls.BalanceServiceImpls;
import com.geektrust.metrocard.service.impls.CheckInServiceImpl;
import com.geektrust.metrocard.summary.StationSummary;

@DisplayName("App Test")
class AppTest {
    
    private ICommand checkICommand;
    private BalanceService balanceService;
    private CheckInService checkInService;

    @BeforeEach
    void setup() {
        balanceService = new BalanceServiceImpls();
        checkInService = new CheckInServiceImpl(balanceService);
        checkICommand = new CheckINCommand(checkInService, balanceService);
    }

    @Test
    void testAdultSingleJourneyFare() {
        MetroCard card = new MetroCard("MC1", 200);
        checkInService.checkIn(card, PassengerType.ADULT, Station.CENTRAL);

        //assertEquals(200, card.getInitialBalance() - card.getBalance());
        assertEquals(200, checkInService.getStationSummary(Station.CENTRAL).getTotalCollection());
    }

    @Test
    void testSeniorCitizenReturnJourney() {
        MetroCard card = new MetroCard("MC2", 500);

        // First trip
        checkInService.checkIn(card, PassengerType.SENIOR_CITIZEN, Station.CENTRAL);

        // Return trip
        checkInService.checkIn(card, PassengerType.SENIOR_CITIZEN, Station.AIRPORT);

        StationSummary airportSummary = checkInService.getStationSummary(Station.AIRPORT);
        //assertEquals(50, airportSummary.getDiscount()); // discount recorded
        assertEquals(50, airportSummary.getTotalCollection()); // half fare collected
    }

    @Test
    void testKidJourneyWithRechargeAndServiceFee() {
        MetroCard card = new MetroCard("MC3", 20); // insufficient balance

        checkInService.checkIn(card, PassengerType.KID, Station.CENTRAL);

        StationSummary centralSummary = checkInService.getStationSummary(Station.CENTRAL);

        // Kid fare = 50, shortfall = 30, recharge fee = 1 (2% of 30)
        assertEquals(51, centralSummary.getTotalCollection());
        //assertEquals(0, centralSummary.getDiscount());
    }

     
    @Test
    void testPassengerCountOrdering() {
        MetroCard card1 = new MetroCard("MC4", 500);
        MetroCard card2 = new MetroCard("MC5", 500);

        checkInService.checkIn(card1, PassengerType.ADULT, Station.CENTRAL);
        checkInService.checkIn(card2, PassengerType.KID, Station.CENTRAL);
        checkInService.checkIn(card2, PassengerType.KID, Station.CENTRAL);

        StationSummary summary = checkInService.getStationSummary(Station.CENTRAL);
        int kidCount = summary.getPassengerCounts().get(PassengerType.KID);
        int adultCount = summary.getPassengerCounts().get(PassengerType.ADULT);
        // Counts: KID = 2, ADULT = 1
        assertEquals(2, kidCount);
        assertEquals(1, adultCount);

    }

    @Test
    void testGetCardById() {

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, 
             () -> balanceService.getCardbyId("HJHJ56") 
        );

        assertEquals("some problem with your card id", ex.getMessage());
    }

    @Test
    void testPassengerGetsDiscountOnCompletingJourney() {
        MetroCard card = new MetroCard("MCINDORE09", 50);

        checkInService.checkIn(card, PassengerType.ADULT, Station.CENTRAL);
        checkInService.checkIn(card, PassengerType.ADULT, Station.AIRPORT);
        checkInService.checkIn(card, PassengerType.ADULT, Station.CENTRAL);

        StationSummary stationSummary = checkInService.getStationSummary(Station.CENTRAL);

        assertEquals(407, stationSummary.getTotalCollection());

    }

    @Test
    public void testCheckInParameters() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, 
             () -> checkICommand.invoke("CHECK_IN ADULT CENTRAL")
        );

        assertEquals("incorrect parameters", ex.getMessage());
    }


    @Test
    public void testCheckInCommandInvokeCard() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, 
             () -> checkICommand.invoke("CHECK_IN MC1 ADULT CENTRAL")
        );

        assertEquals("some problem with your card id", ex.getMessage());
    }
}
