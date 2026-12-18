package com.akshat.catalog.security.redis;

public interface TokenBlacklistService {

    boolean isBlacklisted(String token);
}
