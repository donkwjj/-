package com.example.device.security;

public final class UserContext {

    private static final ThreadLocal<LoginUser> HOLDER = new ThreadLocal<>();

    private UserContext() {
    }

    public static void set(LoginUser loginUser) {
        HOLDER.set(loginUser);
    }

    public static LoginUser get() {
        return HOLDER.get();
    }

    public static Long userId() {
        LoginUser loginUser = HOLDER.get();
        return loginUser == null ? null : loginUser.getId();
    }

    public static String username() {
        LoginUser loginUser = HOLDER.get();
        return loginUser == null ? null : loginUser.getUsername();
    }

    public static String roleCode() {
        LoginUser loginUser = HOLDER.get();
        return loginUser == null ? null : loginUser.getRoleCode();
    }

    public static void clear() {
        HOLDER.remove();
    }
}
