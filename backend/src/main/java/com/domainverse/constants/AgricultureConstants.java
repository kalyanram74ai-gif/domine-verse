package com.domainverse.constants;

public final class AgricultureConstants {
    private AgricultureConstants() {}

    public static final String MODULE_CODE = "AGRICULTURE";
    public static final String MODULE_NAME = "Agriculture";
    public static final int DEFAULT_PAGE_SIZE = 10;
    public static final int MAX_EXPORT_ROWS = 10000;
    public static final String STATUS_ACTIVE = "ACTIVE";
    public static final String STATUS_INACTIVE = "INACTIVE";
    public static final String STATUS_PENDING = "PENDING";
    public static final String STATUS_COMPLETED = "COMPLETED";
    public static final String STATUS_CANCELLED = "CANCELLED";
    public static final String STATUS_FAILED = "FAILED";
    public static final String CACHE_PREFIX = "dv:agriculture:";
    public static final long CACHE_TTL_SECONDS = 300;
}
