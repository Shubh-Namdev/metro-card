package com.geektrust.metrocard.model;

public class StationDiscount {
    private Station station;
    private boolean customerDiscounted;

    public StationDiscount(Station station, boolean customerDiscounted) {
        this.station = station;
        this.customerDiscounted = customerDiscounted;
    }
    public Station getStation() {
        return station;
    }
    public void setStation(Station station) {
        this.station = station;
    }
    public boolean isCustomerDiscounted() {
        return customerDiscounted;
    }
    public void setCustomerDiscounted(boolean customerDiscounted) {
        this.customerDiscounted = customerDiscounted;
    }

    
}
