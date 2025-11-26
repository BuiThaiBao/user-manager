package vn.vti.dtn2504.usermanager.entity;

import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;


@Getter
@Setter
public class CustomUserDetails extends User {
    private final Long id;

    public CustomUserDetails(String username, String password , Collection<? extends GrantedAuthority> authorities, Long id) {
        super(username,password,authorities);
        this.id = id;
    }
    public Long getId() {
        return id;
    }
}
