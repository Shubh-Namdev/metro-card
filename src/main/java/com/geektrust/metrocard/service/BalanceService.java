package com.geektrust.metrocard.service;

import com.geektrust.metrocard.model.MetroCard;

public interface BalanceService {
    
    void add(String id, int balance);
    MetroCard getCardbyId(String cardId);
    void updateCard(MetroCard card);
}
