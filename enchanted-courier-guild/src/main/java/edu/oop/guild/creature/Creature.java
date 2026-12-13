package edu.oop.guild.creature;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.RealmType;

import java.util.Objects;

/**
 * Base type for every courier creature. A creature can carry a request only if
 * the request is headed to its native realm and is not heavier than its capacity.
 */
public abstract class Creature {
    public abstract String name();

    public abstract int carryingCapacityKg();

    public abstract RealmType nativeRealm();

    public boolean canCarry(DeliveryRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        return request.getDestinationRealm() == nativeRealm()
                && request.getWeightKg() <= carryingCapacityKg();
    }
}
