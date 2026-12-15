package edu.oop.guild.notification;

public final class LegacyOwlScroll {

    public String dispatchScroll(String recipient, String inscription) {

        if (recipient == null || recipient.isBlank()
        		|| inscription == null || inscription.isBlank()) {
            throw new IllegalArgumentException("Recipient and inscription must not be blank");
        }

        return "Owl scroll sent to " + recipient + ": " + inscription;
    }
}