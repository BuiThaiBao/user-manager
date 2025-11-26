package vn.vti.dtn2504.usermanager.dto.request;


import lombok.*;

import javax.validation.constraints.NotNull;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateAccountRequest {

    @NotNull
    private String username;
    @NotNull
    private String password;
    @NotNull
    private String email;
    @NotNull
    private String fullName;
    @NotNull
    private String address;
    @NotNull
    private String phoneNumber;

}
