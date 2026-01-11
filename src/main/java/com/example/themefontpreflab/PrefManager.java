package com.example.themefontpreflab;

import android.content.Context;
import android.content.SharedPreferences;

public class PrefManager {

    private static final String PREF_NAME = "UserSettings";
    private static final String KEY_THEME = "theme";
    private static final String KEY_FONT = "fontSize";

    SharedPreferences prefs;
    SharedPreferences.Editor editor;

    public PrefManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = prefs.edit();
    }

    public void saveSettings(String theme, int fontSize) {
        editor.putString(KEY_THEME, theme);
        editor.putInt(KEY_FONT, fontSize);
        editor.apply(); // recommended
    }

    public String getTheme() {
        return prefs.getString(KEY_THEME, "Blue"); // default
    }

    public int getFontSize() {
        return prefs.getInt(KEY_FONT, 18); // default
    }
}
