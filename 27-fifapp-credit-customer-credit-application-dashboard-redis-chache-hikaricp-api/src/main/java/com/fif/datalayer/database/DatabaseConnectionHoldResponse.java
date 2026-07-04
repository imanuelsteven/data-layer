package com.fif.datalayer.database;

public record DatabaseConnectionHoldResponse(
                String message,
                long durationMs,
                String connectionDescription,
                DatabasePoolStatus poolStatusWhileHeld) {
}
