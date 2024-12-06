package com.example.foodapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.foodapp.model.request.LoginRequest
import com.example.foodapp.model.response.LoginResponse
import com.example.foodapp.retrofit.RetrofitService
import com.example.foodapp.service.ApiService
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.create

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.login)


        val signUpText = findViewById<TextView>(R.id.signup_text)
        signUpText.setOnClickListener {

            val intent = Intent(this, SignUpActivity::class.java)
            startActivity(intent)
        }

        val inputEmail = findViewById<EditText>(R.id.login_email)
        val inputPassword = findViewById<EditText>(R.id.login_password)
        val button = findViewById<Button>(R.id.login)

        val retrofitService = RetrofitService()
        val authApi = retrofitService.getRetrofit().create(ApiService::class.java)


        button.setOnClickListener {
            val email = inputEmail.text.toString().trim()
            val password = inputPassword.text.toString().trim()

            val loginRequest = LoginRequest(email, password)

            authApi.login(loginRequest).enqueue(object : Callback<LoginResponse> {
                override fun onResponse(call: Call<LoginResponse>, response: Response<LoginResponse>) {
                    if (response.isSuccessful && response.body() != null) {
                        if (response.body()!!.success) {
                            Toast.makeText(this@LoginActivity, "Login Successful!", Toast.LENGTH_SHORT).show()
                        } else {
                            Toast.makeText(this@LoginActivity, response.body()!!.message, Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        Toast.makeText(this@LoginActivity, "Login Failed!", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<LoginResponse>, t: Throwable) {
                    Toast.makeText(this@LoginActivity, "Error occurred: ${t.message}", Toast.LENGTH_SHORT).show()
                    Log.e(LoginActivity::class.java.simpleName, "Error occurred", t)
                }
            })
        }
    }


        }
