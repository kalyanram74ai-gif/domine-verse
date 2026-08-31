package com.domainverse.util;

public final class MessageKeys {
    private MessageKeys() {}

    public static final String AUTH_LOGIN_SUCCESS = "auth.login.success";
    public static final String AUTH_LOGIN_FAILED = "auth.login.failed";
    public static final String AUTH_REGISTER_SUCCESS = "auth.register.success";
    public static final String AUTH_UNAUTHORIZED = "auth.unauthorized";
    public static final String AUTH_FORBIDDEN = "auth.forbidden";
    public static final String AUTH_TOKEN_EXPIRED = "auth.token.expired";
    public static final String AUTH_TOKEN_INVALID = "auth.token.invalid";

    public static final String USER_CREATED = "user.created";
    public static final String USER_UPDATED = "user.updated";
    public static final String USER_DELETED = "user.deleted";
    public static final String USER_NOT_FOUND = "user.not_found";
    public static final String USER_EXISTS = "user.exists";

    public static final String RESOURCE_NOT_FOUND = "resource.not_found";
    public static final String RESOURCE_CREATED = "resource.created";
    public static final String RESOURCE_UPDATED = "resource.updated";
    public static final String RESOURCE_DELETED = "resource.deleted";
    public static final String VALIDATION_FAILED = "validation.failed";

    public static final String FINTECH_TRANSFER_SUCCESS = "fintech.transfer.success";
    public static final String FINTECH_PAYMENT_SUCCESS = "fintech.payment.success";
    public static final String FINTECH_INSUFFICIENT_FUNDS = "fintech.insufficient_funds";
    public static final String FINTECH_ACCOUNT_FROZEN = "fintech.account.frozen";

    public static final String HEALTHCARE_APPOINTMENT_BOOKED = "healthcare.appointment.booked";
    public static final String HEALTHCARE_APPOINTMENT_CANCELLED = "healthcare.appointment.cancelled";

    public static final String SECURITY_THREAT_DETECTED = "security.threat.detected";
    public static final String SECURITY_INCIDENT_OPENED = "security.incident.opened";

    public static final String LOGISTICS_SHIPMENT_CREATED = "logistics.shipment.created";
    public static final String LOGISTICS_DELIVERED = "logistics.delivered";

    public static final String GENERIC_SUCCESS = "generic.success";
    public static final String GENERIC_ERROR = "generic.error";
}
