package uz.pdp.oshxona.repository;

import uz.pdp.oshxona.model.AuthUser;

import java.util.List;
import java.util.Optional;

public interface AuthUserRepository {

    AuthUser save(AuthUser authUser);

    Optional<AuthUser> findById(String id);

    List<AuthUser> findAll();

    Optional<AuthUser> findByUsername(String username);

    Optional<AuthUser> findByChatId(String chatId);
}
