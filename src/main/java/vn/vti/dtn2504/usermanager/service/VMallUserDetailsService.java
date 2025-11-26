package vn.vti.dtn2504.usermanager.service;


import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import vn.vti.dtn2504.usermanager.entity.User;
import vn.vti.dtn2504.usermanager.repository.UserRepository;

import java.util.Collection;
import java.util.List;

@Service
@Slf4j

public class VMallUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    public VMallUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException(username));
        return new VMallUserDetails(user);


    }
    public static class VMallUserDetails implements UserDetails {
        private final User user;

        public VMallUserDetails(User user) {
            this.user = user;
        }

        // Hàm quan trọng nhất để lấy ID
        public Long getId() {
            return user.getId();
        }
        public String getEmail(){
            return user.getEmail();
        }
        public String getFullName(){
            return user.getFullName();
        }
        public String getAddress(){
            return user.getAddress();
        }
        public String getPhoneNumber(){
            return user.getPhoneNumber();
        }

        @Override
        public Collection<? extends GrantedAuthority> getAuthorities() {
            return List.of(); // Hoặc convert role từ user.getRoles() nếu có
        }

        @Override
        public String getPassword() {
            return user.getPassword();
        }

        @Override
        public String getUsername() {
            return user.getUsername();
        }

        @Override
        public boolean isAccountNonExpired() { return true; }

        @Override
        public boolean isAccountNonLocked() { return true; }

        @Override
        public boolean isCredentialsNonExpired() { return true; }

        @Override
        public boolean isEnabled() { return true; }
    }
}
