package com.example.findme;

import android.content.Context;
import android.content.SharedPreferences;

public class UserStore {
    private static final String PREF = "user_store";
    private static final String KEY_PREFIX = "user_pw_";

    private final SharedPreferences sp;

    public UserStore(Context ctx) {
        sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
    }

    public boolean userExists(String email) {
        return sp.contains(KEY_PREFIX + email);
    }

    public boolean saveUser(String email, String passwordHash) {
        return sp.edit().putString(KEY_PREFIX + email, passwordHash).commit();
    }

    public String getPasswordHash(String email) {
        return sp.getString(KEY_PREFIX + email, null);
    }
}