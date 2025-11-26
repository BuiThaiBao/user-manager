package vn.vti.dtn2504.usermanager.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import vn.vti.dtn2504.usermanager.client.payload.request.SendNotificationRequest;
import vn.vti.dtn2504.usermanager.dto.request.CreateAccountRequest;
import vn.vti.dtn2504.usermanager.dto.response.CreateAccountResponse;
import vn.vti.dtn2504.usermanager.entity.User;
import vn.vti.dtn2504.usermanager.enums.ErrorCode;
import vn.vti.dtn2504.usermanager.repository.UserRepository;
import vn.vti.dtn2504.usermanager.service.UserService;

import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    @Value("${queue.notification.routing-key}")
    private String routingKey;
    @Value("${queue.notification.exchange}")
    private String exchangeName;

    @Override
    public CreateAccountResponse createAccount(CreateAccountRequest request) {
        log.info("START ==> create account with request: {}", request);

        if (userRepository.existsByUsername(request.getUsername())) {
            log.warn("Username {} already exists", request.getUsername());
            return new CreateAccountResponse(
                    request.getUsername(),
                    null,
                    null,
                    "Username already exists",
                    ErrorCode.ERROR.getCode()
            );
        }

        User newUser = createUser(request);
        userRepository.save(newUser);
        log.info("User {} created successfully", newUser.getUsername());

        sendWelcomeNotification(newUser);

        log.info("END <== create account successfully for user {}", newUser.getUsername());
        return new CreateAccountResponse(
                newUser.getUsername(),
                newUser.getEmail(),
                newUser.getFullName(),
                newUser.getUsername() + " has been created",
                ErrorCode.SUCCESS.getCode()
        );
    }

    private User createUser(CreateAccountRequest request) {
        return User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .email(request.getEmail())
                .address(request.getAddress())
                .phoneNumber(request.getPhoneNumber())
                .fullName(request.getFullName())
                .build();
    }

    private void sendWelcomeNotification(User user) {
        log.info("Sending welcome notification to {}", user.getEmail());

        Map<String, Object> params = objectMapper.convertValue(user, Map.class);

        SendNotificationRequest notificationRequest = SendNotificationRequest.builder()
                .message("Welcome")
                .title("Chúc mừng đăng kí thành công")
                .templateCode("WELCOME_EMAIL")
                .sendTo(user.getEmail())
                .param(params)
                .build();

        try {
            rabbitTemplate.convertAndSend(exchangeName, routingKey, notificationRequest);
            log.info("Successfully sent welcome notification to {}", user.getEmail());
        } catch (Exception e) {
            log.error("Failed to send welcome notification for user {}", user.getUsername(), e);
        }
    }
}
