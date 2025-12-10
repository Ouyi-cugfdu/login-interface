package com.liuxiaoyu.loginprofileapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    private lateinit var userManager: UserManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // 初始化UserManager
        userManager = UserManager(this)

        // 获取当前登录用户，未登录则返回登录页
        val currentUser = userManager.getCurrentUser()
        if (currentUser == null) {
            Toast.makeText(this, "请先登录", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, MainActivity::class.java))
            finish()
            return
        }

        // 显示登录的用户名
        val tvUsernameValue = findViewById<TextView>(R.id.tvUsernameValue)
        tvUsernameValue.text = currentUser

        // 绑定所有点击事件
        setupClickListeners()
    }

    private fun setupClickListeners() {
        // 1. 退出登录按钮
        val btnLogout = findViewById<Button>(R.id.btnLogout)
        btnLogout.setOnClickListener {
            userManager.logout()
            Toast.makeText(this, "已退出登录", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        // 2. 个人信息
        val llPersonalInfo = findViewById<LinearLayout>(R.id.llPersonalInfo)
        llPersonalInfo?.setOnClickListener {
            Toast.makeText(this, "个人信息功能开发中", Toast.LENGTH_SHORT).show()
        }

        // 3. 我的收藏
        val llMyCollection = findViewById<LinearLayout>(R.id.llMyCollection)
        llMyCollection?.setOnClickListener {
            Toast.makeText(this, "我的收藏功能开发中", Toast.LENGTH_SHORT).show()
        }

        // 4. 浏览历史
        val llHistory = findViewById<LinearLayout>(R.id.llHistory)
        llHistory?.setOnClickListener {
            Toast.makeText(this, "浏览历史功能开发中", Toast.LENGTH_SHORT).show()
        }

        // 5. 设置
        val llSetting = findViewById<LinearLayout>(R.id.llSetting)
        llSetting?.setOnClickListener {
            Toast.makeText(this, "设置功能开发中", Toast.LENGTH_SHORT).show()
        }

        // 6. 关于我们（修复llAbout报错核心）
        val llAbout = findViewById<LinearLayout>(R.id.llAbout)
        llAbout?.setOnClickListener {
            Toast.makeText(this, "关于我们功能开发中", Toast.LENGTH_SHORT).show()
        }

        // 7. 意见反馈
        val llFeedback = findViewById<LinearLayout>(R.id.llFeedback)
        llFeedback?.setOnClickListener {
            Toast.makeText(this, "意见反馈功能开发中", Toast.LENGTH_SHORT).show()
        }
    }
}