package com.budgettravel.util;

import org.springframework.http.ResponseCookie;

public class CookieUtil {
    
    private static final String COOKIE_NAME = "travel_auth";
    private static final int MAX_AGE = 7 * 24 * 60 * 60; // 7 days
    
    public static String createAuthCookie(String userId) {
        ResponseCookie cookie = ResponseCookie.from(COOKIE_NAME, userId)
                .httpOnly(true)
                .secure(false) // Set to true in production with HTTPS
                .path("/")
                .maxAge(MAX_AGE)
                .sameSite("Lax")
                .build();
        
        return cookie.toString();
    }
    
    public static String createLogoutCookie() {
        ResponseCookie cookie = ResponseCookie.from(COOKIE_NAME, "")
                .httpOnly(true)
                .secure(false)
                .path("/")
                .maxAge(0)
                .sameSite("Lax")
                .build();
        
        return cookie.toString();
    }
}