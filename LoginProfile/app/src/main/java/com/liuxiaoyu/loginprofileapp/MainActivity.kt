package com.liuxiaoyu.loginprofileapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var userManager: UserManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 初始化用户管理器
        userManager = UserManager(this)

        // 在后台初始化默认用户（admin/123456等）
        lifecycleScope.launch {
            userManager.initializeDefaultUsers()
        }

        // 🔧 **关键修改：删除或注释掉下面这段自动跳转的代码！**
        // ---------------------------------------------------
        // val currentUser = userManager.getCurrentUser()
        // if (currentUser != null) {
        //     startActivity(Intent(this, ProfileActivity::class.java))
        //     finish()
        //     return
        // }
        // ---------------------------------------------------
        // 删除或注释后，应用将始终显示登录界面，等待你输入。

        setupClickListeners()
    }

    private fun setupClickListeners() {
        // 登录按钮点击事件
        findViewById<android.widget.Button>(R.id.btnLogin).setOnClickListener {
            // ✅ 关键修改：使用 android.widget.EditText 来查找原生输入框
            val username = findViewById<android.widget.EditText>(R.id.etUsername).text.toString()
            val password = findViewById<android.widget.EditText>(R.id.etPassword).text.toString()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "请输入用户名和密码", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 使用协程在后台验证用户
            lifecycleScope.launch {
                val isValid = userManager.validateUser(username, password)

                // 切换回主线程更新UI
                runOnUiThread {
                    if (isValid) {
                        // 1. 保存登录状态
                        userManager.setCurrentUser(username)
                        // 2. 提示成功
                        Toast.makeText(this@MainActivity, "登录成功", Toast.LENGTH_SHORT).show()
                        // 3. 跳转到个人中心
                        val intent = Intent(this@MainActivity, ProfileActivity::class.java)
                        startActivity(intent)
                        // 4. 关闭登录页面
                        finish()
                    } else {
                        Toast.makeText(this@MainActivity, "用户名或密码错误", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }

        // 微信登录点击事件（功能占位）
        findViewById<android.widget.LinearLayout>(R.id.llWechat).setOnClickListener {
            Toast.makeText(this, "微信登录功能开发中", Toast.LENGTH_SHORT).show()
        }

        // Apple登录点击事件（功能占位）
        findViewById<android.widget.LinearLayout>(R.id.llApple).setOnClickListener {
            Toast.makeText(this, "Apple登录功能开发中", Toast.LENGTH_SHORT).show()
        }
    }
}