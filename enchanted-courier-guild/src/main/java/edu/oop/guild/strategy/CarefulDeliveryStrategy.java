package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

import java.util.Objects;

public class CarefulDeliveryStrategy implements DeliveryCostStrategy {
    private static final int BASE_FEE = 10;
    private static final int COINS_PER_KG = 1;
    private static final int COINS_PER_LEAGUE = 2;
    private static final int HANDLING_FEE = 12;

    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        return BASE_FEE
                + COINS_PER_KG * request.getWeightKg()
                + COINS_PER_LEAGUE * request.getDistanceLeagues()
                + HANDLING_FEE
                + riskFee(request);
    }

    private int riskFee(DeliveryRequest request) {
        return switch (request.getPackageType()) {
            case FOOD -> 0;
            case POTION -> 5;
            case ARTIFACT -> 17;
        };
    }
}
