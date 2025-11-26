package vn.vti.dtn2504.usermanager.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.vti.dtn2504.common.api.response.ApiResponse;
import vn.vti.dtn2504.usermanager.dto.request.CreateAccountRequest;
import vn.vti.dtn2504.usermanager.dto.response.CreateAccountResponse;
import vn.vti.dtn2504.usermanager.enums.ErrorCode;
import vn.vti.dtn2504.usermanager.service.UserService;

@RestController
@RequestMapping(value = "/api/v1/users/accounts")
@RequiredArgsConstructor
@Slf4j
public class UserAccountController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<ApiResponse<CreateAccountResponse>> createAccount(
            @RequestBody CreateAccountRequest request) {
        log.info("START ==> create account with request: {}", request);
        CreateAccountResponse response = userService.createAccount(request);
        if (ErrorCode.SUCCESS.getCode().equals(response.getErrorCode())) {
            log.info("END <== create account successfully for user {}", request.getUsername());
            return ResponseEntity.ok(ApiResponse.success(response));
        } else {
            log.error("END <== create account failed for user {}: {}", request.getUsername(), response.getMessage());
            return ResponseEntity.badRequest()
                    .body((ApiResponse<CreateAccountResponse>) ApiResponse.error(response.getMessage(), response.getErrorCode()));
        }
    }
}
