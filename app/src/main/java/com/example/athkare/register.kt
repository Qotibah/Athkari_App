package com.example.athkare

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class register : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var firestore: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)
        val usernameInput = findViewById<EditText>(R.id.usernameInput)
        val emailInput = findViewById<EditText>(R.id.emailInput)
        val passwordInput = findViewById<EditText>(R.id.passwordInput)
        val registerButton = findViewById<Button>(R.id.registerButton)
        val loginText = findViewById<TextView>(R.id.loginText)

        // تهيئة Firebase Auth و Firestore
        auth = FirebaseAuth.getInstance()
        firestore = FirebaseFirestore.getInstance()

        registerButton.setOnClickListener {
            val username = usernameInput.text.toString().trim()
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString().trim()

            if (username.isEmpty()) {
                usernameInput.error = "يرجى إدخال اسم المستخدم"
                usernameInput.requestFocus()
                return@setOnClickListener
            }

            if (email.isEmpty()) {
                emailInput.error = "يرجى إدخال البريد الإلكتروني"
                emailInput.requestFocus()
                return@setOnClickListener
            }

            if (password.isEmpty() || password.length < 6) {
                passwordInput.error = "كلمة المرور يجب أن تكون 6 أحرف على الأقل"
                passwordInput.requestFocus()
                return@setOnClickListener
            }

            // إنشاء حساب باستخدام Firebase Authentication
            auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        // الحصول على معرف المستخدم الحالي
                        val userId = auth.currentUser?.uid

                        // إنشاء خريطة بيانات المستخدم
                        val user = hashMapOf(
                            "username" to username,
                            "email" to email
                        )

                        // تخزين بيانات المستخدم في Firestore
                        userId?.let {
                            firestore.collection("users").document(it).set(user)
                                .addOnSuccessListener {
                                    Toast.makeText(this, "تم إنشاء الحساب بنجاح", Toast.LENGTH_SHORT).show()
                                    // الانتقال إلى صفحة القرآن أو أي صفحة تانية
                                    // startActivity(Intent(this, Quran::class.java))
                                    finish()
                                }
                                .addOnFailureListener { e ->
                                    Toast.makeText(this, "خطأ في حفظ البيانات: ${e.message}", Toast.LENGTH_SHORT).show()
                                }
                        }
                    } else {
                        Toast.makeText(this, "خطأ في إنشاء الحساب: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                    }
                }
        }

        // عند الضغط على "هل لديك حساب؟ تسجيل الدخول"
        loginText.setOnClickListener {
            startActivity(Intent(this, login::class.java))
            finish()
        }
    }
}