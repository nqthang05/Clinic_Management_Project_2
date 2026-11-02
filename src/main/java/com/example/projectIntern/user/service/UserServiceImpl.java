package com.example.projectIntern.user.service;

import com.example.projectIntern.user.dto.UserRequestDTO;
import com.example.projectIntern.user.dto.UserResponseDTO;
import com.example.projectIntern.user.entity.Role;
import com.example.projectIntern.user.entity.User;
import com.example.projectIntern.user.mapper.UserMapper;
import com.example.projectIntern.user.repository.RoleRepository;
import com.example.projectIntern.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;

    @Override
    public List<UserResponseDTO> getAllActiveUsers() {
        return userRepository.findByIsActiveTrue()
                .stream()
                .map(userMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponseDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy User ID: " + id));
        return userMapper.toResponseDTO(user);
    }

    @Override
    public UserResponseDTO createUser(UserRequestDTO requestDTO) {
        if (userRepository.existsByUsername(requestDTO.getUsername())) {
            throw new RuntimeException("Username đã tồn tại!");
        }
        if (requestDTO.getEmail() != null && userRepository.existsByEmail(requestDTO.getEmail())) {
            throw new RuntimeException("Email đã tồn tại!");
        }

        Role role = roleRepository.findById(requestDTO.getRoleId())
                .orElseThrow(() -> new RuntimeException("Role không tồn tại!"));

        User user = userMapper.toEntity(requestDTO);
        user.setRole(role);
        user.setIsActive(true);
        // Lát add Security sẽ encode password tại đây

        return userMapper.toResponseDTO(userRepository.save(user));
    }

    @Override
    public UserResponseDTO updateUser(Long id, UserRequestDTO requestDTO) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy User ID: " + id));

        Role role = roleRepository.findById(requestDTO.getRoleId())
                .orElseThrow(() -> new RuntimeException("Role không tồn tại!"));

        userMapper.updateEntityFromDTO(requestDTO, user);
        user.setRole(role);

        return userMapper.toResponseDTO(userRepository.save(user));
    }

    @Override
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy User ID: " + id));
        user.setIsActive(false); // Xóa mềm
        userRepository.save(user);
    }
}