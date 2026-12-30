package com.finsight.repository;
import com.finsight.config.DatabaseConnection;
import com.finsight.model.User;

import java.sql.*;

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
}
