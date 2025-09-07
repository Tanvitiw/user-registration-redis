package com.tsm.userregistration.infrastructure.repository;

import com.tsm.userregistration.domain.model.User;
import com.tsm.userregistration.domain.repository.UserRepository;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.Optional;

@Repository
public class UserRepositoryImpl implements UserRepository {

    private final String url = "jdbc:mysql://localhost:3306/registration";
    private final String username = "root";
    private final String password = "Tiger";

    @Override
    public User save(User user) {
        String spCall = "{CALL USP_ManageUser(?, ?, ?, ?, ?, ?, ?)}";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             CallableStatement stmt = conn.prepareCall(spCall)) {

            stmt.setString(1, "INSERT");
            stmt.setNull(2, Types.INTEGER);
            stmt.setString(3, user.getFirstName());
            stmt.setString(4, user.getLastName());
            stmt.setString(5, user.getEmail());
            stmt.setString(6, user.getPassword());
            stmt.setString(7, user.getPhone());

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                user.setUserId(rs.getInt("NewUserId"));
            }
            return user;

        } catch (SQLException e) {
            throw new RuntimeException("Error saving user: " + e.getMessage(), e);
        }
    }

    @Override
    public Optional<User> findById(Integer userId) {
        String spCall = "{CALL USP_ManageUser(?, ?, ?, ?, ?, ?, ?)}";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             CallableStatement stmt = conn.prepareCall(spCall)) {

            stmt.setString(1, "GET_BY_ID");
            stmt.setInt(2, userId);
            stmt.setNull(3, Types.VARCHAR);
            stmt.setNull(4, Types.VARCHAR);
            stmt.setNull(5, Types.VARCHAR);
            stmt.setNull(6, Types.VARCHAR);
            stmt.setNull(7, Types.VARCHAR);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                User user = new User(
                        rs.getInt("UserId"),
                        rs.getString("FirstName"),
                        rs.getString("LastName"),
                        rs.getString("Email"),
                        rs.getString("PasswordHash"),
                        rs.getString("Phone")
                );
                return Optional.of(user);
            }
            return Optional.empty();

        } catch (SQLException e) {
            throw new RuntimeException("Error fetching user: " + e.getMessage(), e);
        }
    }

    @Override
    public Optional<User> findByEmail(String email) {
        String spCall = "{CALL USP_ManageUser(?, ?, ?, ?, ?, ?, ?)}";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             CallableStatement stmt = conn.prepareCall(spCall)) {

            stmt.setString(1, "GET_BY_EMAIL");
            stmt.setNull(2, Types.INTEGER);
            stmt.setNull(3, Types.VARCHAR);
            stmt.setNull(4, Types.VARCHAR);
            stmt.setString(5, email);
            stmt.setNull(6, Types.VARCHAR);
            stmt.setNull(7, Types.VARCHAR);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                User user = new User(
                        rs.getInt("UserId"),
                        rs.getString("FirstName"),
                        rs.getString("LastName"),
                        rs.getString("Email"),
                        rs.getString("PasswordHash"),
                        rs.getString("Phone")
                );
                return Optional.of(user);
            }
            return Optional.empty();

        } catch (SQLException e) {
            throw new RuntimeException("Error fetching user by email: " + e.getMessage(), e);
        }
    }

    @Override
    public User update(User user) {
        String spCall = "{CALL USP_ManageUser(?, ?, ?, ?, ?, ?, ?)}";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             CallableStatement stmt = conn.prepareCall(spCall)) {

            stmt.setString(1, "UPDATE");
            stmt.setInt(2, user.getUserId());
            stmt.setString(3, user.getFirstName());
            stmt.setString(4, user.getLastName());
            stmt.setNull(5, Types.VARCHAR);
            stmt.setNull(6, Types.VARCHAR);
            stmt.setString(7, user.getPhone());

            stmt.executeQuery();
            return user;

        } catch (SQLException e) {
            throw new RuntimeException("Error updating user: " + e.getMessage(), e);
        }
    }

    @Override
    public Optional<User> login(String email, String passwordStr) {
        String spCall = "{CALL USP_ManageUser(?, ?, ?, ?, ?, ?, ?)}";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             CallableStatement stmt = conn.prepareCall(spCall)) {

            stmt.setString(1, "LOGIN");
            stmt.setNull(2, Types.INTEGER);
            stmt.setNull(3, Types.VARCHAR);
            stmt.setNull(4, Types.VARCHAR);
            stmt.setString(5, email);
            stmt.setString(6, passwordStr);
            stmt.setNull(7, Types.VARCHAR);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                User user = new User(
                        rs.getInt("UserId"),
                        rs.getString("FirstName"),
                        rs.getString("LastName"),
                        rs.getString("Email"),
                        rs.getString("PasswordHash"),
                        rs.getString("Phone")
                );
                return Optional.of(user);
            }
            return Optional.empty();

        } catch (SQLException e) {
            throw new RuntimeException("Error login user: " + e.getMessage(), e);
        }
    }
}
