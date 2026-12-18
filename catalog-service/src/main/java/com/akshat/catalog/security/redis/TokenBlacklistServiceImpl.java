package com.akshat.catalog.security.redis;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TokenBlacklistServiceImpl implements TokenBlacklistService{

    private static final String BLACKLIST_PREFIX = "blacklist:";
    private final RedisTemplate<String,Object> redisTemplate;

    @Override
    public boolean isBlacklisted(String token) {
       return Boolean.TRUE.equals(redisTemplate.hasKey(BLACKLIST_PREFIX+token));
    }

}
