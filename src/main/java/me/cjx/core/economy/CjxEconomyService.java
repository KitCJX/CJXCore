package me.cjx.core.economy;

import java.math.BigDecimal;
import java.util.UUID;

public interface CjxEconomyService {
    BigDecimal getBalance(UUID playerId);

    void setBalance(UUID playerId, String playerName, BigDecimal amount);

    boolean deposit(UUID playerId, String playerName, BigDecimal amount);

    boolean withdraw(UUID playerId, String playerName, BigDecimal amount);

    boolean withdrawForPurchase(UUID playerId, String playerName, BigDecimal amount, String reason);

    boolean transfer(UUID fromPlayerId, String fromPlayerName, UUID toPlayerId, String toPlayerName, BigDecimal amount);

    String format(BigDecimal amount);
}
