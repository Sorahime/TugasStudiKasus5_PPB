package com.sofia.dailyjournal.utils
import android.content.Context

class PrefManager(context: Context) {

    private val prefs = context.getSharedPreferences("journal_prefs", Context.MODE_PRIVATE)

    companion object {
        const val KEY_USER_NAME = "user_name"
        const val KEY_DARK_MODE = "dark_mode"
        const val KEY_REMINDER = "reminder_enabled"
    }

    fun setUserName(name: String) {
        prefs.edit().putString(KEY_USER_NAME, name).apply()
    }

    fun getUserName(): String? {
        return prefs.getString(KEY_USER_NAME, null)
    }

    fun setDarkMode(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_DARK_MODE, enabled).apply()
    }

    fun isDarkMode(): Boolean {
        return prefs.getBoolean(KEY_DARK_MODE, false)
    }

    fun setReminder(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_REMINDER, enabled).apply()
    }

    fun isReminderEnabled(): Boolean {
        return prefs.getBoolean(KEY_REMINDER, false)
    }
}