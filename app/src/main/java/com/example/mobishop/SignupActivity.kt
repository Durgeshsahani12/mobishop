
    package com.example.mobishop

    import android.content.Intent
    import android.os.Bundle
    import android.widget.Button
    import android.widget.EditText
    import android.widget.Toast
    import androidx.appcompat.app.AppCompatActivity
    import com.example.mobishop.R

    class SignupActivity : AppCompatActivity() {

        private lateinit var etName: EditText
        private lateinit var etEmail: EditText
        private lateinit var etPassword: EditText
        private lateinit var etConfirmPassword: EditText
        private lateinit var btnSignup: Button

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContentView(R.layout.activitysignup)
            val btnSignupActivity = findViewById<Button>(R.id.btnSignup)

            etName = findViewById(R.id.etName)
            etEmail = findViewById(R.id.etEmail)
            etPassword = findViewById(R.id.etPassword)
            etConfirmPassword = findViewById(R.id.etConfirmPassword)
            btnSignup = findViewById(R.id.btnSignup)

            btnSignup.setOnClickListener {
                val name = etName.text.toString().trim()
                val email = etEmail.text.toString().trim()
                val password = etPassword.text.toString()
                val confirmPassword = etConfirmPassword.text.toString()

                if (name.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                    Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    Toast.makeText(this, "Please enter a valid email", Toast.LENGTH_SHORT).show()
                } else if (password != confirmPassword) {
                    Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
                } else {
                    // You can proceed with registration logic here
                    Toast.makeText(this, "Signup Successful!", Toast.LENGTH_SHORT).show()
                    // e.g. call backend API or save user details
                    startActivity(Intent(this, SigninActivity::class.java))

                }
            }
        }
    }
