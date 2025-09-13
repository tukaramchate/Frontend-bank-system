package com.bank.frontend.utils;

import com.bank.frontend.models.User;
import java.time.LocalDateTime;

public class SessionManager {
    private static SessionManager instance;
    private User currentUser;
    private LocalDateTime loginTime;
    private boolean isLoggedIn;

    private SessionManager() {
        this.isLoggedIn = false;
    }

    public static SessionManager getInstance() {
        if (instance == null) {
            instance = new SessionManager();
        }
        return instance;
    }

    public void startSession(User user) {
        this.currentUser = user;
        this.loginTime = LocalDateTime.now();
        this.isLoggedIn = true;

        // Update last login time
        if (user != null) {
            user.setLastLogin(loginTime);
        }

        System.out.println("Session started for user: " + user.getUsername());
    }

    public void endSession() {
        if (currentUser != null) {
            System.out.println("Session ended for user: " + currentUser.getUsername());
        }
        this.currentUser = null;
        this.loginTime = null;
        this.isLoggedIn = false;
    }

    public boolean isLoggedIn() {
        return isLoggedIn && currentUser != null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public LocalDateTime getLoginTime() {
        return loginTime;
    }

    public String getCurrentUserRole() {
        return currentUser != null ? currentUser.getRole() : null;
    }

    public int getCurrentUserId() {
        return currentUser != null ? currentUser.getUserId() : -1;
    }

    public String getCurrentUsername() {
        return currentUser != null ? currentUser.getUsername() : null;
    }

    public boolean hasRole(String role) {
        return currentUser != null && role.equals(currentUser.getRole());
    }

    public boolean isAdmin() {
        return hasRole("ADMIN");
    }

    public boolean isCashier() {
        return hasRole("CASHIER");
    }

    public boolean isManager() {
        return hasRole("MANAGER");
    }

    public long getSessionDurationMinutes() {
        if (loginTime != null) {
            return java.time.Duration.between(loginTime, LocalDateTime.now()).toMinutes();
        }
        return 0;
    }
}