package com.domainverse.constants;

public final class InsuranceConstants {
    private InsuranceConstants() {}

    public static final String MODULE_CODE = "INSURANCE";
    public static final String MODULE_NAME = "Insurance";
    public static final int DEFAULT_PAGE_SIZE = 10;
    public static final int MAX_EXPORT_ROWS = 10000;
    public static final String STATUS_ACTIVE = "ACTIVE";
    public static final String STATUS_INACTIVE = "INACTIVE";
    public static final String STATUS_PENDING = "PENDING";
    public static final String STATUS_COMPLETED = "COMPLETED";
    public static final String STATUS_CANCELLED = "CANCELLED";
    public static final String STATUS_FAILED = "FAILED";
    public static final String CACHE_PREFIX = "dv:insurance:";
    public static final long CACHE_TTL_SECONDS = 300;
}
