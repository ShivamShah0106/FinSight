package com.finsight.repository;
import com.finsight.model.User;
import java.sql.SQLException;

public interface UserRepository {
    User save(User user) throws SQLException;
}
