package br.com.fiap.globalsolution.service;

import br.com.fiap.globalsolution.entity.User;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

public class TokenServiceTest {
    private TokenService tokenService;

    @BeforeEach
    void setUp() {
        tokenService = new TokenService();
        ReflectionTestUtils.setField(tokenService, "secret", "minha-chave-secreta-de-teste");
    }

    @Test
    void testGenerateAndValidateToken() {
        User user = new User();
        user.setLogin("testuser");
        String token = tokenService.generateToken(user);
        Assertions.assertNotNull(token);
        String subject = tokenService.validateToken(token);
        Assertions.assertEquals("testuser", subject);
    }

    @Test
    void testValidateToken_InvalidToken() {
        Assertions.assertThrows(JWTVerificationException.class, () -> {
            tokenService.validateToken("tokenInvalido");
        });
    }
}

