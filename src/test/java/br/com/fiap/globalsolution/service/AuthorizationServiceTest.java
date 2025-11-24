package br.com.fiap.globalsolution.service;

import br.com.fiap.globalsolution.entity.User;
import br.com.fiap.globalsolution.repository.UserRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

public class AuthorizationServiceTest {
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private AuthorizationService authorizationService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testLoadUserByUsername_UserFound() {
        UserDetails usuario = mock(UserDetails.class);
        when(userRepository.findByLogin(anyString())).thenReturn(usuario);
        UserDetails result = authorizationService.loadUserByUsername("abc");
        Assertions.assertNotNull(result);
        verify(userRepository, times(1)).findByLogin("abc");
    }


}

