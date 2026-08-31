package com.domainverse.config;

import com.domainverse.entity.*;
import com.domainverse.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final UserRepository userRepository;
    private final DomainRepository domainRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(RoleRepository roleRepository,
                           PermissionRepository permissionRepository,
                           UserRepository userRepository,
                           DomainRepository domainRepository,
                           PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
        this.userRepository = userRepository;
        this.domainRepository = domainRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) {
        logger.info("Initializing DomainVerse core data...");
        initPermissions();
        initRoles();
        initDomains();
        initAdminUser();
        logger.info("DomainVerse core data initialization complete.");
    }

    private void initPermissions() {
        if (permissionRepository.count() > 0) return;

        List<Permission> permissions = Arrays.asList(
                createPermission("USER_CREATE", "Create users", "USER", "CREATE", Permission.PermissionType.CREATE),
                createPermission("USER_READ", "View users", "USER", "READ", Permission.PermissionType.READ),
                createPermission("USER_UPDATE", "Update users", "USER", "UPDATE", Permission.PermissionType.UPDATE),
                createPermission("USER_DELETE", "Delete users", "USER", "DELETE", Permission.PermissionType.DELETE),
                createPermission("ROLE_MANAGE", "Manage roles", "ROLE", "MANAGE", Permission.PermissionType.MANAGE),
                createPermission("DOMAIN_MANAGE", "Manage domains", "DOMAIN", "MANAGE", Permission.PermissionType.MANAGE),
                createPermission("AUDIT_READ", "View audit logs", "AUDIT", "READ", Permission.PermissionType.READ),
                createPermission("REPORT_READ", "View reports", "REPORT", "READ", Permission.PermissionType.READ),
                createPermission("ANALYTICS_READ", "View analytics", "ANALYTICS", "READ", Permission.PermissionType.READ),
                createPermission("SETTINGS_MANAGE", "Manage settings", "SETTINGS", "MANAGE", Permission.PermissionType.MANAGE),
                createPermission("FINTECH_ACCESS", "Access FinTech module", "FINTECH", "EXECUTE", Permission.PermissionType.EXECUTE),
                createPermission("HEALTHCARE_ACCESS", "Access Healthcare module", "HEALTHCARE", "EXECUTE", Permission.PermissionType.EXECUTE),
                createPermission("CYBERSECURITY_ACCESS", "Access Cybersecurity module", "CYBERSECURITY", "EXECUTE", Permission.PermissionType.EXECUTE),
                createPermission("NETWORKING_ACCESS", "Access Networking module", "NETWORKING", "EXECUTE", Permission.PermissionType.EXECUTE),
                createPermission("EMBEDDED_ACCESS", "Access Embedded Systems module", "EMBEDDED", "EXECUTE", Permission.PermissionType.EXECUTE),
                createPermission("LOGISTICS_ACCESS", "Access Logistics module", "LOGISTICS", "EXECUTE", Permission.PermissionType.EXECUTE),
                createPermission("EDUCATION_ACCESS", "Access Education module", "EDUCATION", "EXECUTE", Permission.PermissionType.EXECUTE),
                createPermission("AGRICULTURE_ACCESS", "Access Agriculture module", "AGRICULTURE", "EXECUTE", Permission.PermissionType.EXECUTE),
                createPermission("LEGAL_ACCESS", "Access LegalTech module", "LEGAL", "EXECUTE", Permission.PermissionType.EXECUTE),
                createPermission("INSURANCE_ACCESS", "Access InsurTech module", "INSURANCE", "EXECUTE", Permission.PermissionType.EXECUTE),
                createPermission("PROPTECH_ACCESS", "Access PropTech module", "PROPTECH", "EXECUTE", Permission.PermissionType.EXECUTE)
        );
        permissionRepository.saveAll(permissions);
        logger.info("Created {} permissions", permissions.size());
    }

    private Permission createPermission(String name, String desc, String resource, String action,
                                        Permission.PermissionType type) {
        Permission p = Permission.builder()
                .name(name)
                .description(desc)
                .resource(resource)
                .action(action)
                .permissionType(type)
                .build();
        p.setIsActive(true);
        return p;
    }

    private void initRoles() {
        if (roleRepository.count() > 0) return;

        Set<Permission> allPermissions = new HashSet<>(permissionRepository.findAll());

        Role superAdmin = createRole("SUPER_ADMIN", "Full system access", true, allPermissions);
        Role platformAdmin = createRole("PLATFORM_ADMIN", "Platform administration", true,
                filterPermissions(allPermissions, "USER_", "ROLE_", "DOMAIN_", "AUDIT_", "SETTINGS_"));
        Role domainManager = createRole("DOMAIN_MANAGER", "Manage domain modules", false,
                filterPermissions(allPermissions, "_ACCESS", "REPORT_", "ANALYTICS_"));
        Role domainSpecialist = createRole("DOMAIN_SPECIALIST", "Domain specialist access", false,
                filterPermissions(allPermissions, "_ACCESS"));
        Role analyst = createRole("ANALYST", "Analytics and reporting", false,
                filterPermissions(allPermissions, "REPORT_", "ANALYTICS_", "USER_READ"));
        Role manager = createRole("MANAGER", "Team and user management", false,
                filterPermissions(allPermissions, "USER_", "REPORT_", "ANALYTICS_"));
        Role employee = createRole("EMPLOYEE", "Standard employee access", false,
                filterPermissions(allPermissions, "USER_READ"));
        Role customer = createRole("CUSTOMER", "Customer portal access", false, Set.of());
        Role viewer = createRole("VIEWER", "Read-only access", false,
                filterPermissions(allPermissions, "USER_READ", "REPORT_READ", "ANALYTICS_READ"));

        roleRepository.saveAll(List.of(
                superAdmin, platformAdmin, domainManager, domainSpecialist,
                analyst, manager, employee, customer, viewer
        ));
        logger.info("Created system roles");
    }

    private Role createRole(String name, String desc, boolean system, Set<Permission> permissions) {
        Role role = Role.builder()
                .name(name)
                .description(desc)
                .isSystemRole(system)
                .permissions(new HashSet<>(permissions))
                .build();
        role.setIsActive(true);
        return role;
    }

    private Set<Permission> filterPermissions(Set<Permission> all, String... prefixes) {
        Set<Permission> result = new HashSet<>();
        for (Permission p : all) {
            for (String prefix : prefixes) {
                if (p.getName().startsWith(prefix) || p.getName().endsWith(prefix) || p.getName().contains(prefix)) {
                    result.add(p);
                    break;
                }
            }
        }
        return result;
    }

    private void initDomains() {
        if (domainRepository.count() > 0) return;

        List<Domain> domains = Arrays.asList(
                createDomain("FinTech", "FINTECH", "Financial Technology Management System", "FaUniversity", "#10B981", 1),
                createDomain("Healthcare", "HEALTHCARE", "Healthcare Management System", "FaHospital", "#EF4444", 2),
                createDomain("Cybersecurity", "CYBERSECURITY", "Cybersecurity Monitoring & Management", "FaShieldAlt", "#8B5CF6", 3),
                createDomain("Networking", "NETWORKING", "Network Management System", "FaNetworkWired", "#3B82F6", 4),
                createDomain("Embedded Systems", "EMBEDDED", "Embedded Device Management Platform", "FaMicrochip", "#F59E0B", 5),
                createDomain("Logistics", "LOGISTICS", "Logistics & Supply Chain Management", "FaTruck", "#06B6D4", 6),
                createDomain("Education", "EDUCATION", "Education Management System", "FaGraduationCap", "#EC4899", 7),
                createDomain("Agriculture", "AGRICULTURE", "Smart Agriculture Management", "FaSeedling", "#22C55E", 8),
                createDomain("LegalTech", "LEGAL", "Legal Case Management System", "FaBalanceScale", "#6366F1", 9),
                createDomain("InsurTech", "INSURANCE", "Insurance Management System", "FaFileContract", "#14B8A6", 10),
                createDomain("PropTech", "PROPTECH", "Property Technology Management", "FaBuilding", "#F97316", 11)
        );
        domainRepository.saveAll(domains);
        logger.info("Created {} domains", domains.size());
    }

    private Domain createDomain(String name, String code, String desc, String icon, String color, int order) {
        Domain d = Domain.builder()
                .name(name)
                .code(code)
                .description(desc)
                .icon(icon)
                .color(color)
                .displayOrder(order)
                .status(Domain.DomainStatus.ACTIVE)
                .build();
        d.setIsActive(true);
        return d;
    }

    private void initAdminUser() {
        if (userRepository.existsByUsername("admin")) return;

        Role superAdmin = roleRepository.findByName("SUPER_ADMIN")
                .orElseThrow(() -> new RuntimeException("SUPER_ADMIN role not found"));

        User admin = User.builder()
                .username("admin")
                .email("admin@domainverse.com")
                .password(passwordEncoder.encode("Admin@123"))
                .firstName("System")
                .lastName("Administrator")
                .status(User.UserStatus.ACTIVE)
                .emailVerified(true)
                .failedLoginAttempts(0)
                .roles(Set.of(superAdmin))
                .build();
        admin.setIsActive(true);
        userRepository.save(admin);
        logger.info("Created default admin user (username: admin, password: Admin@123)");
    }
}
