package com.example.findme;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    private static final String PREF = "session_pref";
    private static final String KEY_EMAIL = "logged_in_email";

    private final SharedPreferences sp;

    public SessionManager(Context ctx) {
        sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
    }

    public void setLoggedInEmail(String email) {
        sp.edit().putString(KEY_EMAIL, email).apply();
    }

    public String getLoggedInEmail() {
        return sp.getString(KEY_EMAIL, null);
    }

    public void logout() {
        sp.edit().remove(KEY_EMAIL).apply();
    }
}
