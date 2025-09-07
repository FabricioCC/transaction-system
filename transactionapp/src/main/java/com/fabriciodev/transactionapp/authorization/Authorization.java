package com.fabriciodev.transactionapp.authorization;

public record Authorization (
    String reason,
    boolean approved
) {
    
    public boolean isAuthorized() {
        return approved;
    }
}
