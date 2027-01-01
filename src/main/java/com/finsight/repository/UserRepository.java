package com.finsight.repository;
import com.finsight.model.User;
import java.sql.SQLException;
import java.util.Optional;

public interface UserRepository {
    User save(User user) throws SQLException;
    Optional<User> findByEmail(String email) throws SQLException;
}
