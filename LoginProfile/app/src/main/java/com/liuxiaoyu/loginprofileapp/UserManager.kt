package com.liuxiaoyu.loginprofileapp

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class UserManager(private val context: Context) {

    private val prefs: SharedPreferences by lazy {
        context.getSharedPreferences("user_data", Context.MODE_PRIVATE)
    }

    // 预置管理员账号
    private val defaultUsers = listOf(
        "admin" to "123456",
        "user1" to "password1",
        "user2" to "password2"
    )

    // 初始化默认用户
    suspend fun initializeDefaultUsers() = withContext(Dispatchers.IO) {
        val initialized = prefs.getBoolean("users_initialized", false)
        if (!initialized) {
            defaultUsers.forEach { (username, password) ->
                saveUser(username, password)
            }
            prefs.edit().putBoolean("users_initialized", true).apply()
        }
    }

    // 保存用户（简单示例：只保存用户名密码）
    fun saveUser(username: String, password: String) {
        prefs.edit().apply {
            putString("user_$username", password)
            apply()
        }
    }

    // 验证用户
    fun validateUser(username: String, password: String): Boolean {
        val savedPassword = prefs.getString("user_$username", null)
        return savedPassword == password
    }

    // 获取当前登录用户
    fun getCurrentUser(): String? {
        return prefs.getString("current_user", null)
    }

    // 设置当前登录用户
    fun setCurrentUser(username: String) {
        prefs.edit().putString("current_user", username).apply()
    }

    // 退出登录
    fun logout() {
        prefs.edit().remove("current_user").apply()
    }
}