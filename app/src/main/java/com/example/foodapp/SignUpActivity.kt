package com.example.foodapp

import android.os.Bundle
import android.util.Log
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import com.example.foodapp.model.request.SignupRequest
import com.example.foodapp.model.response.SignupResponse
import com.example.foodapp.retrofit.RetrofitService
import com.example.foodapp.service.ApiService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class SignUpActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.signup)

        val inputName = findViewById<EditText>(R.id.signup_name)
        val inputEmail = findViewById<EditText>(R.id.signup_email)
        val inputPassword = findViewById<EditText>(R.id.signup_password)
        val inputRePassword = findViewById<EditText>(R.id.signup_repassword)
        val button = findViewById<AppCompatButton>(R.id.signup)

        val retrofitService = RetrofitService()
        val authApi = retrofitService.getRetrofit().create(ApiService::class.java)

        button.setOnClickListener {
            val name = inputName.text.toString().trim()
            val email = inputEmail.text.toString().trim()
            val password = inputPassword.text.toString().trim()
            val rePassword = inputRePassword.text.toString().trim()

            if (name.isEmpty() || email.isEmpty() || password.isEmpty() || rePassword.isEmpty()) {
                Toast.makeText(this, "All fields are required!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password != rePassword) {
                Toast.makeText(this, "Passwords do not match!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val signUpRequest = SignupRequest(name, email, password, rePassword)

            authApi.signup(signUpRequest).enqueue(object : Callback<SignupResponse> {
                override fun onResponse(call: Call<SignupResponse>, response: Response<SignupResponse>) {
                    if (response.isSuccessful && response.body() != null) {
                        if (response.body()!!.success) {
                            Toast.makeText(this@SignUpActivity, "Registired Successful!", Toast.LENGTH_SHORT).show()
                        } else {
                            Toast.makeText(this@SignUpActivity, response.body()!!.message, Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        Toast.makeText(this@SignUpActivity, "Register Failed!", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<SignupResponse>, t: Throwable) {
                    Toast.makeText(this@SignUpActivity, "Error occurred: ${t.message}", Toast.LENGTH_SHORT).show()
                    Log.e(SignUpActivity::class.java.simpleName, "Error occurred", t)
                }
            })
        }
    }
}
