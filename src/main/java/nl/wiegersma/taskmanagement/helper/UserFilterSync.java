package nl.wiegersma.taskmanagement.helper;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import nl.wiegersma.taskmanagement.entity.Users;
import nl.wiegersma.taskmanagement.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;


public class UserFilterSync extends OncePerRequestFilter {

    private final UserRepository userRepository;

    public UserFilterSync(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication != null && authentication.getPrincipal() instanceof Jwt jwt) {
            String keycloakId = jwt.getSubject();
            String emailInToken = jwt.getClaimAsString("email");

            if (keycloakId != null && emailInToken != null) {
                userRepository.findBySub(keycloakId).ifPresentOrElse(
                        existingUser -> {
                            if (!emailInToken.equals(existingUser.getEMail())) {
                                existingUser.setEMail(emailInToken);
                                userRepository.save(existingUser);
                            }
                        },
                        () -> {
                            Users newUser = new Users();
                            newUser.setSub(keycloakId);
                            newUser.setEMail(emailInToken);
                            userRepository.save(newUser);
                        }
                );
            }
        }

        filterChain.doFilter(request, response);
    }
}

