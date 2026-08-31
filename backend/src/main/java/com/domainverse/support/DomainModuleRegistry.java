package com.domainverse.support;

import java.util.*;

public final class DomainModuleRegistry {

    public static final class ModuleInfo {
        public final String code;
        public final String name;
        public final String basePath;
        public final String color;
        public final List<String> entities;

        public ModuleInfo(String code, String name, String basePath, String color, List<String> entities) {
            this.code = code;
            this.name = name;
            this.basePath = basePath;
            this.color = color;
            this.entities = entities;
        }
    }

    private static final List<ModuleInfo> MODULES = List.of(
            new ModuleInfo("FINTECH", "FinTech", "/api/fintech", "#10B981",
                    List.of("Account", "Wallet", "Transaction", "Payment", "Budget", "Expense", "Income", "FraudAlert")),
            new ModuleInfo("HEALTHCARE", "Healthcare", "/api/healthcare", "#EF4444",
                    List.of("Patient", "Doctor", "Appointment", "Department", "MedicalRecord", "Prescription", "LabReport", "HospitalBilling")),
            new ModuleInfo("CYBERSECURITY", "Cybersecurity", "/api/cybersecurity", "#8B5CF6",
                    List.of("Threat", "SecurityIncident", "Vulnerability", "SecurityAlert", "SecurityLog", "RiskAssessment")),
            new ModuleInfo("NETWORKING", "Networking", "/api/networking", "#3B82F6",
                    List.of("NetworkDevice", "NetworkAlert", "NetworkLog", "NetworkPerformance")),
            new ModuleInfo("EMBEDDED", "Embedded Systems", "/api/embedded", "#F59E0B",
                    List.of("EmbeddedDevice", "SensorData", "Firmware", "DeviceAlert", "DeviceConfig")),
            new ModuleInfo("LOGISTICS", "Logistics", "/api/logistics", "#06B6D4",
                    List.of("Shipment", "Vehicle", "Driver", "Warehouse", "Route")),
            new ModuleInfo("EDUCATION", "Education", "/api/education", "#EC4899",
                    List.of("Student", "Teacher", "Course", "Subject", "Attendance", "Exam", "Mark", "Assignment")),
            new ModuleInfo("AGRICULTURE", "Agriculture", "/api/agriculture", "#22C55E",
                    List.of("Farm", "Crop", "Farmer", "SoilReading", "Irrigation", "Harvest")),
            new ModuleInfo("LEGAL", "LegalTech", "/api/legal", "#6366F1",
                    List.of("LegalClient", "Lawyer", "LegalCase", "Hearing", "CaseDocument", "LegalTask")),
            new ModuleInfo("INSURANCE", "InsurTech", "/api/insurance", "#14B8A6",
                    List.of("InsuranceCustomer", "Policy", "Claim", "Premium")),
            new ModuleInfo("PROPTECH", "PropTech", "/api/proptech", "#F97316",
                    List.of("Property", "PropertyOwner", "Tenant", "Rental", "MaintenanceRequest"))
    );

    private DomainModuleRegistry() {}

    public static List<ModuleInfo> all() {
        return MODULES;
    }

    public static Optional<ModuleInfo> findByCode(String code) {
        if (code == null) return Optional.empty();
        return MODULES.stream().filter(m -> m.code.equalsIgnoreCase(code)).findFirst();
    }

    public static List<String> allCodes() {
        return MODULES.stream().map(m -> m.code).toList();
    }

    public static int moduleCount() {
        return MODULES.size();
    }

    public static int totalEntityTypes() {
        return MODULES.stream().mapToInt(m -> m.entities.size()).sum();
    }
}
