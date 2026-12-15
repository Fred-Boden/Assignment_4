package edu.oop.guild.service;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.factory.RealmFactory;
import edu.oop.guild.log.GuildLog;
import edu.oop.guild.model.DeliveryPlan;
import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.strategy.DeliveryCostStrategy;

import java.util.Objects;

public final class DeliveryPlanner {

    private final RealmFactory factory;
    private final DeliveryCostStrategy strategy;
    private final GuildLog log;

    public DeliveryPlanner(RealmFactory factory, DeliveryCostStrategy strategy, GuildLog log) {
        this.factory = Objects.requireNonNull(factory, "factory");
        this.strategy = Objects.requireNonNull(strategy, "strategy");
        this.log = Objects.requireNonNull(log, "log");
    }

    public DeliveryPlan plan(DeliveryRequest request) {

        Objects.requireNonNull(request, "request");

        // Create courier
        Creature courier = factory.createCourier();

        if (!courier.canCarry(request)) {
            throw new IllegalStateException("Courier cannot carry this request in its destination realm");
        }

        // Create delivery label
        String label = request.getPackageType().label()+ " to " + request.getDestinationRealm().displayName();

        // Apply package seal
        String sealedLabel = factory.createSeal().apply(label);

        // Calculate delivery cost
        int price = strategy.estimateCoins(request);

        // Create delivery plan
        DeliveryPlan plan = new DeliveryPlan(request, courier, sealedLabel, price);

        // Record successful delivery plan
        log.record(plan.summary());

        return plan;
    }
}