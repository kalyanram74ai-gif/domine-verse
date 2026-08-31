package com.domainverse.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public final class ReferenceNumberGenerator {
    private static final AtomicLong SEQUENCE = new AtomicLong(1);
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    private ReferenceNumberGenerator() {}

    public static String generate(String prefix) {
        String ts = LocalDateTime.now().format(FMT);
        long seq = SEQUENCE.getAndIncrement() % 100000;
        String uuid = UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        return String.format("%s-%s-%05d-%s", prefix, ts, seq, uuid);
    }

    public static String transactionRef() { return generate("TXN"); }
    public static String paymentRef() { return generate("PAY"); }
    public static String accountRef() { return generate("ACC"); }
    public static String shipmentRef() { return generate("SHP"); }
    public static String claimRef() { return generate("CLM"); }
    public static String caseRef() { return generate("CSE"); }
    public static String appointmentRef() { return generate("APT"); }
    public static String incidentRef() { return generate("INC"); }
    public static String policyRef() { return generate("POL"); }
    public static String deviceRef() { return generate("DEV"); }
}
