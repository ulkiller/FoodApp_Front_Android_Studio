package com.example.foodapp

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.foodapp.model.request.LoginRequest
import com.example.foodapp.model.response.UserResponse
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
            val username = inputEmail.text.toString().trim()
            val password = inputPassword.text.toString().trim()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this,
                    "All fields are required!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val loginRequest = LoginRequest(username, password)

            authApi.login(loginRequest).enqueue(object : Callback<UserResponse> {
                override fun onResponse(call: Call<UserResponse>, response: Response<UserResponse>) {
                    if (response.isSuccessful && response.body() != null) {
                        if (response.body()!!.success && response.body()!!.statusCode == 200) {

                            val accessToken = response.body()!!.accessToken

                            val sharedPreferences = getSharedPreferences("AppPrefs", Context.MODE_PRIVATE)
                            sharedPreferences.edit()
                                .putString("ACCESS_TOKEN", accessToken)
                                .apply()

                            val intent = Intent(this@LoginActivity, HomeActivity::class.java)
                            startActivity(intent)
                            finish()

                            Toast.makeText(this@LoginActivity,
                                "Login Successful!", Toast.LENGTH_SHORT).show()
                        } else {
                            Toast.makeText(this@LoginActivity,
                                "Login Failed! Pls try again...", Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        val errorMessage = when (response.code()) {
                            400 -> "Invalid request! Please check your input and try again."
                            403 -> "Unauthorized access! Please log in and try again."
                            500 -> "Server error! Please try again later."
                            else -> "Registration failed. Error code: ${response.code()}"
                        }
                        Toast.makeText(this@LoginActivity,
                            errorMessage, Toast.LENGTH_LONG).show()
                    }
                }

                override fun onFailure(call: Call<UserResponse>, t: Throwable) {
                    Toast.makeText(
                        this@LoginActivity,
                        "An error occurred: ${t.message ?: "Unable to connect to the server."}",
                        Toast.LENGTH_LONG
                    ).show()
                    Log.e(SignUpActivity::class.java.simpleName, "Error occurred", t)
                }
            })
        }
    }


        }
