package com.finsight.repository;
import com.finsight.config.DatabaseConnection;
import com.finsight.model.User;
import com.finsight.model.UserType;

import java.sql.*;
import java.util.Optional;

public class JdbcUserRepository implements UserRepository{
    @Override
    public User save(User user) throws SQLException {
        String sql="INSERT INTO finsight.users(name,email,password_hash,phone,user_type) VALUES (?,?,?,?,?)";
        try(Connection connection=DatabaseConnection.getConnection()){
            try(PreparedStatement preparedStatement=connection.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
                preparedStatement.setString(1,user.getName());
                preparedStatement.setString(2,user.getEmail());
                preparedStatement.setString(3,user.getPasswordHash());
                preparedStatement.setString(4,user.getPhone());
                preparedStatement.setString(5,user.getUserType().name());
                int rowAffected=preparedStatement.executeUpdate();
                if (rowAffected != 1) {
                    throw new SQLException("User registration failed.");
                }
                try(ResultSet generatedKeys=preparedStatement.getGeneratedKeys()){
                    if(generatedKeys.next()){
                        long id=generatedKeys.getLong(1);
                        user.assignGeneratedId(id);
                        return user;
                    }
                }
                throw new SQLException("User ID was not generated.");
            }
        }
    }
    @Override
    public Optional<User> findByEmail(String email) throws SQLException{
        String sql="SELECT user_id,name,email,password_hash,phone,user_type FROM finsight.users WHERE email=?;";
        try(Connection connection=DatabaseConnection.getConnection()){
            try(PreparedStatement preparedStatement=connection.prepareStatement(sql)){
                preparedStatement.setString(1,email);

                try(ResultSet resultSet=preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                        long userId = resultSet.getLong("user_id");
                        String name = resultSet.getString("name");
                        String userEmail = resultSet.getString("email");
                        String passwordHash = resultSet.getString("password_hash");
                        String phone = resultSet.getString("phone");
                        UserType userType = UserType.valueOf(resultSet.getString("user_type"));

                        User user = new User(name, userEmail, passwordHash, phone, userType);
                        user.assignGeneratedId(userId);

                        return Optional.of(user);
                    }
                }
                return Optional.empty();
            }
        }
    }
}
