package com.url.shortener.project;

import java.time.Instant;

public record DtoUrlData(
    Integer clickCount,
    Instant createdAt
) {}
