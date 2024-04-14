package de.noviamc.noviaverify.discord.utils;

import de.noviamc.noviaverify.NoviaVerify;

import java.util.*;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class TokenUtil {

    private final Map<String, ScheduledFuture<?>> tokenList = new HashMap<>();

    public String createToken() {
        String token = UUID.randomUUID().toString().split("-")[0];
        this.removeTokenWithDelay(token);
        return token;
    }

    private void removeTokenWithDelay(String token) {
        NoviaVerify.getInstance().getBungeeAPI().getScheduler().asyncSchedule(() -> tokenList.remove(token), 120, TimeUnit.SECONDS);
    }

    private void removeToken(String token) {
        if(this.tokenList.containsKey(token)) {
            this.tokenList.get(token).cancel(false);
            this.tokenList.remove(token);
        }
    }
}
