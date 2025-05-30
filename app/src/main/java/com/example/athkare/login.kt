package com.example.athkare

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.os.registerForAllProfilingResults
import com.google.firebase.auth.FirebaseAuth

class login : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.login_activity)

        auth = FirebaseAuth.getInstance()

        val emailInput = findViewById<EditText>(R.id.emailInput)
        val passwordInput = findViewById<EditText>(R.id.passwordInput)
        val loginButton = findViewById<Button>(R.id.loginButton)
        val registerText = findViewById<TextView>(R.id.registerText)
        val forgotPasswordText = findViewById<TextView>(R.id.forgotPasswordText)
        val alatkarpage = findViewById<Button>(R.id.alathkar)

        alatkarpage.setOnClickListener {
            val intent = Intent(this, alathkarpage::class.java)
            startActivity(intent)
        }


        loginButton.setOnClickListener {
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "يرجى تعبئة جميع الحقول", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        Toast.makeText(this, "تم تسجيل الدخول بنجاح", Toast.LENGTH_SHORT).show()
                        // انتقل للصفحة الرئيسية
                       // startActivity(Intent(this, MainActivity::class.java))
                        finish()
                    } else {
                        Toast.makeText(this, "فشل تسجيل الدخول: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                    }
                }
        }

        registerText.setOnClickListener {
            // انتقل لصفحة إنشاء حساب
            startActivity(Intent(this, register::class.java))
        }

//        forgotPasswordText.setOnClickListener {
//            // انتقل لصفحة استعادة كلمة المرور
//            startActivity(Intent(this, ResetPassword::class.java))
//        }
    }
}