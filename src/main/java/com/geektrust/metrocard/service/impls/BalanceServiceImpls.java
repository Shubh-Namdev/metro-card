package com.geektrust.metrocard.service.impls;

import java.util.HashMap;
import java.util.Map;
import com.geektrust.metrocard.model.MetroCard;
import com.geektrust.metrocard.service.BalanceService;

public class BalanceServiceImpls implements BalanceService{
    
    private final Map<String, MetroCard> cards = new HashMap<>();

    @Override
    public void add(String id, int balance) {
        MetroCard card = new MetroCard(id, balance);

        cards.put(id, card);
    }

    @Override
    public MetroCard getCardbyId(String cardId) {
        MetroCard card = cards.get(cardId);
        if (card == null) 
           throw new IllegalArgumentException("some problem with your card id");
        return card;
    }

    @Override
    public void updateCard(MetroCard card) {
        cards.put(card.getId(), card);
    }
}
