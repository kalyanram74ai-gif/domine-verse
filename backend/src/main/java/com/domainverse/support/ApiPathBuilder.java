package com.domainverse.support;

public final class ApiPathBuilder {
    private final StringBuilder path = new StringBuilder("/api");

    private ApiPathBuilder() {}

    public static ApiPathBuilder create() {
        return new ApiPathBuilder();
    }

    public ApiPathBuilder domain(String domain) {
        path.append("/").append(domain.toLowerCase());
        return this;
    }

    public ApiPathBuilder resource(String resource) {
        path.append("/").append(resource);
        return this;
    }

    public ApiPathBuilder id(Long id) {
        path.append("/").append(id);
        return this;
    }

    public ApiPathBuilder action(String action) {
        path.append("/").append(action);
        return this;
    }

    public String build() {
        return path.toString();
    }

    public static String of(String domain, String resource) {
        return create().domain(domain).resource(resource).build();
    }

    public static String of(String domain, String resource, Long id) {
        return create().domain(domain).resource(resource).id(id).build();
    }

    public static String of(String domain, String resource, Long id, String action) {
        return create().domain(domain).resource(resource).id(id).action(action).build();
    }
}
