package com.TaskManagerAssignment.TaskManagerApp.service;

import com.TaskManagerAssignment.TaskManagerApp.dto.AuthResponse;
import com.TaskManagerAssignment.TaskManagerApp.dto.LoginRequest;
import com.TaskManagerAssignment.TaskManagerApp.dto.RegisterRequest;
import com.TaskManagerAssignment.TaskManagerApp.dto.UserResponse;
import com.TaskManagerAssignment.TaskManagerApp.entity.AppUser;
import com.TaskManagerAssignment.TaskManagerApp.exception.ConflictException;
import com.TaskManagerAssignment.TaskManagerApp.exception.UnauthorizedException;
import com.TaskManagerAssignment.TaskManagerApp.repository.UserRepository;
import com.TaskManagerAssignment.TaskManagerApp.security.JwtService;
import java.util.Locale;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserService implements UserDetailsService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtService jwtService;

	public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtService = jwtService;
	}

	public AuthResponse register(RegisterRequest registerRequest) {
		String email = normalizeEmail(registerRequest.getEmail());
		if (userRepository.existsByEmailIgnoreCase(email)) {
			throw new ConflictException("An account with this email already exists");
		}

		AppUser user = AppUser.builder()
				.name(registerRequest.getName().trim())
				.email(email)
				.password(passwordEncoder.encode(registerRequest.getPassword()))
				.build();

		AppUser savedUser = userRepository.save(user);
		return buildAuthResponse(savedUser);
	}

	public AuthResponse login(LoginRequest loginRequest) {
		String email = normalizeEmail(loginRequest.getEmail());
		AppUser user = userRepository.findByEmailIgnoreCase(email)
				.orElseThrow(() -> new UnauthorizedException("Invalid email or password"));

		if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
			throw new UnauthorizedException("Invalid email or password");
		}

		return buildAuthResponse(user);
	}

	public AppUser findByEmail(String email) {
		return userRepository.findByEmailIgnoreCase(normalizeEmail(email))
				.orElseThrow(() -> new UsernameNotFoundException("User not found"));
	}

	@Override
	public UserDetails loadUserByUsername(String username) {
		return findByEmail(username);
	}

	private AuthResponse buildAuthResponse(AppUser user) {
		String token = jwtService.generateToken(user);
		return AuthResponse.builder()
				.token(token)
				.tokenType("Bearer")
				.user(UserResponse.builder()
						.id(user.getId())
						.name(user.getName())
						.email(user.getEmail())
						.createdAt(user.getCreatedAt())
						.build())
				.build();
	}

	private String normalizeEmail(String email) {
		return email == null ? null : email.trim().toLowerCase(Locale.ROOT);
	}
}
