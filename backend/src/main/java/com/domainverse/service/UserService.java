package com.domainverse.service;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.UserCreateRequest;
import com.domainverse.dto.UserDto;
import com.domainverse.dto.UserUpdateRequest;
import org.springframework.data.domain.Pageable;

public interface UserService {

    PageResponse<UserDto> getAllUsers(String search, String status, Pageable pageable);

    UserDto getUserById(Long id);

    UserDto createUser(UserCreateRequest request);

    UserDto updateUser(Long id, UserUpdateRequest request);

    void deleteUser(Long id);

    void activateUser(Long id);

    void deactivateUser(Long id);
}
