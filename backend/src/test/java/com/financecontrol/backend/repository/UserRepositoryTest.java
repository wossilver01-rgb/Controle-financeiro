package com.financecontrol.backend.repository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.financecontrol.backend.domain.entity.User;
import com.financecontrol.backend.domain.enums.UserRole;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.ActiveProfiles;

@DataJpaTest
@ActiveProfiles("test")
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldPersistUserWithGeneratedUuidAndTimestamps() {
        User user = new User("Maria Silva", "  Maria.Silva@Example.com ", "hashed-password");

        User saved = userRepository.saveAndFlush(user);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getName()).isEqualTo("Maria Silva");
        assertThat(saved.getEmail()).isEqualTo("maria.silva@example.com");
        assertThat(saved.getRole()).isEqualTo(UserRole.USER);
        assertThat(saved.isActive()).isTrue();
        assertThat(saved.getCreatedAt()).isNotNull();
        assertThat(saved.getUpdatedAt()).isNotNull();
    }

    @Test
    void shouldFindAndCheckExistenceByEmailIgnoringCase() {
        userRepository.saveAndFlush(new User("Joao Santos", "joao@example.com", "hashed-password", UserRole.ADMIN));

        assertThat(userRepository.existsByEmailIgnoreCase("JOAO@EXAMPLE.COM")).isTrue();
        assertThat(userRepository.findByEmailIgnoreCase("Joao@Example.com"))
                .isPresent()
                .get()
                .satisfies(found -> {
                    assertThat(found.getName()).isEqualTo("Joao Santos");
                    assertThat(found.getRole()).isEqualTo(UserRole.ADMIN);
                });
    }

    @Test
    void shouldRejectDuplicateEmail() {
        userRepository.saveAndFlush(new User("User One", "duplicado@example.com", "hash-1"));

        User duplicate = new User("User Two", "DUPLICADO@example.com", "hash-2");

        assertThatThrownBy(() -> userRepository.saveAndFlush(duplicate))
                .isInstanceOf(DataIntegrityViolationException.class);
    }
}
