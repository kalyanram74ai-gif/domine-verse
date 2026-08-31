package com.domainverse.service.impl;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.UserCreateRequest;
import com.domainverse.dto.UserDto;
import com.domainverse.dto.UserUpdateRequest;
import com.domainverse.entity.Role;
import com.domainverse.entity.User;
import com.domainverse.exception.BadRequestException;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.RoleRepository;
import com.domainverse.repository.UserRepository;
import com.domainverse.service.AuditLogService;
import com.domainverse.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuditLogService auditLogService;

    public UserServiceImpl(UserRepository userRepository,
                           RoleRepository roleRepository,
                           PasswordEncoder passwordEncoder,
                           AuditLogService auditLogService) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.auditLogService = auditLogService;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<UserDto> getAllUsers(String search, String status, Pageable pageable) {
        User.UserStatus userStatus = null;
        if (status != null && !status.isBlank()) {
            try {
                userStatus = User.UserStatus.valueOf(status.toUpperCase());
            } catch (IllegalArgumentException ignored) {
            }
        }
        Page<User> page = userRepository.searchUsers(search, userStatus, pageable);
        return PageResponse.from(page.map(UserDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public UserDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
        return UserDto.fromEntity(user);
    }

    @Override
    @Transactional
    public UserDto createUser(UserCreateRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BadRequestException("Username is already taken");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email is already registered");
        }

        Set<Role> roles = resolveRoles(request.getRoleNames());

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .phone(request.getPhone())
                .status(User.UserStatus.ACTIVE)
                .emailVerified(false)
                .failedLoginAttempts(0)
                .roles(roles)
                .build();
        user.setIsActive(true);

        User saved = userRepository.save(user);
        auditLogService.log(null, null, "CREATE_USER", "USER", saved.getId(),
                "User created: " + saved.getUsername(), null, null);
        return UserDto.fromEntity(saved);
    }

    @Override
    @Transactional
    public UserDto updateUser(Long id, UserUpdateRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));

        if (request.getEmail() != null && !request.getEmail().equals(user.getEmail())) {
            if (userRepository.existsByEmail(request.getEmail())) {
                throw new BadRequestException("Email is already registered");
            }
            user.setEmail(request.getEmail());
        }
        if (request.getFirstName() != null) user.setFirstName(request.getFirstName());
        if (request.getLastName() != null) user.setLastName(request.getLastName());
        if (request.getPhone() != null) user.setPhone(request.getPhone());
        if (request.getIsActive() != null) user.setIsActive(request.getIsActive());
        if (request.getStatus() != null) {
            try {
                user.setStatus(User.UserStatus.valueOf(request.getStatus().toUpperCase()));
            } catch (IllegalArgumentException e) {
                throw new BadRequestException("Invalid status: " + request.getStatus());
            }
        }
        if (request.getRoleNames() != null) {
            user.setRoles(resolveRoles(request.getRoleNames()));
        }

        User saved = userRepository.save(user);
        auditLogService.log(null, null, "UPDATE_USER", "USER", saved.getId(),
                "User updated: " + saved.getUsername(), null, null);
        return UserDto.fromEntity(saved);
    }

    @Override
    @Transactional
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
        user.setIsActive(false);
        user.setStatus(User.UserStatus.INACTIVE);
        userRepository.save(user);
        auditLogService.log(null, null, "DELETE_USER", "USER", id,
                "User soft-deleted: " + user.getUsername(), null, null);
    }

    @Override
    @Transactional
    public void activateUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
        user.setIsActive(true);
        user.setStatus(User.UserStatus.ACTIVE);
        userRepository.save(user);
    }

    @Override
    @Transactional
    public void deactivateUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
        user.setIsActive(false);
        user.setStatus(User.UserStatus.INACTIVE);
        userRepository.save(user);
    }

    private Set<Role> resolveRoles(Set<String> roleNames) {
        if (roleNames == null || roleNames.isEmpty()) {
            Role viewer = roleRepository.findByName("VIEWER")
                    .orElseThrow(() -> new ResourceNotFoundException("Role VIEWER not found"));
            return Set.of(viewer);
        }
        Set<Role> roles = new HashSet<>();
        for (String name : roleNames) {
            Role role = roleRepository.findByName(name)
                    .orElseThrow(() -> new ResourceNotFoundException("Role", "name", name));
            roles.add(role);
        }
        return roles;
    }
}
