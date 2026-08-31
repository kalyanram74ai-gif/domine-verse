package com.domainverse.service;

import com.domainverse.dto.UserCreateRequest;
import com.domainverse.dto.UserDto;
import com.domainverse.entity.Role;
import com.domainverse.entity.User;
import com.domainverse.exception.BadRequestException;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.RoleRepository;
import com.domainverse.repository.UserRepository;
import com.domainverse.service.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;
    @Mock
    private RoleRepository roleRepository;
    @Mock
    private PasswordEncoder passwordEncoder;
    @Mock
    private AuditLogService auditLogService;

    @InjectMocks
    private UserServiceImpl userService;

    private Role viewerRole;

    @BeforeEach
    void setUp() {
        viewerRole = Role.builder().name("VIEWER").description("Viewer").isSystemRole(false).build();
        viewerRole.setId(1L);
        viewerRole.setIsActive(true);
    }

    @Test
    void createUser_success() {
        UserCreateRequest request = UserCreateRequest.builder()
                .username("testuser")
                .email("test@example.com")
                .password("Password1!")
                .firstName("Test")
                .lastName("User")
                .build();

        when(userRepository.existsByUsername("testuser")).thenReturn(false);
        when(userRepository.existsByEmail("test@example.com")).thenReturn(false);
        when(roleRepository.findByName("VIEWER")).thenReturn(Optional.of(viewerRole));
        when(passwordEncoder.encode(anyString())).thenReturn("encoded");
        when(userRepository.save(any(User.class))).thenAnswer(inv -> {
            User u = inv.getArgument(0);
            u.setId(10L);
            return u;
        });

        UserDto result = userService.createUser(request);

        assertNotNull(result);
        assertEquals("testuser", result.getUsername());
        assertEquals("test@example.com", result.getEmail());
        verify(userRepository).save(any(User.class));
    }

    @Test
    void createUser_duplicateUsername_throws() {
        UserCreateRequest request = UserCreateRequest.builder()
                .username("existing")
                .email("new@example.com")
                .password("Password1!")
                .build();
        when(userRepository.existsByUsername("existing")).thenReturn(true);

        assertThrows(BadRequestException.class, () -> userService.createUser(request));
    }

    @Test
    void getUserById_notFound_throws() {
        when(userRepository.findById(999L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> userService.getUserById(999L));
    }

    @Test
    void getUserById_success() {
        User user = User.builder()
                .username("admin")
                .email("admin@domainverse.com")
                .password("hash")
                .status(User.UserStatus.ACTIVE)
                .roles(Set.of(viewerRole))
                .build();
        user.setId(1L);
        user.setIsActive(true);
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        UserDto dto = userService.getUserById(1L);
        assertEquals("admin", dto.getUsername());
        assertEquals(1L, dto.getId());
    }
}
