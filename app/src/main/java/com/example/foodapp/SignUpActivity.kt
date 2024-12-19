package com.example.foodapp

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import com.example.foodapp.model.request.RegisterRequest
import com.example.foodapp.model.response.UserResponse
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
        val inputUsername = findViewById<EditText>(R.id.signup_email)
        val inputPassword = findViewById<EditText>(R.id.signup_password)
        val inputRePassword = findViewById<EditText>(R.id.signup_repassword)
        val button = findViewById<AppCompatButton>(R.id.signup)

        val retrofitService = RetrofitService()
        val authApi = retrofitService.getRetrofit().create(ApiService::class.java)

        button.setOnClickListener {
            val nameSurname = inputName.text.toString().trim()
            val username = inputUsername.text.toString().trim()
            val password = inputPassword.text.toString().trim()
            val rePassword = inputRePassword.text.toString().trim()

            if (nameSurname.isEmpty() || username.isEmpty() ||
                password.isEmpty() || rePassword.isEmpty()) {
                Toast.makeText(this,
                    "All fields are required!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password != rePassword) {
                Toast.makeText(this,
                    "Passwords do not match!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val signUpRequest = RegisterRequest(nameSurname, username, password, rePassword)

            authApi.signup(signUpRequest).enqueue(object : Callback<UserResponse> {
                override fun onResponse(call: Call<UserResponse>, response: Response<UserResponse>) {
                    if (response.isSuccessful && response.body() != null) {
                        if (response.body()!!.success && response.body()!!.statusCode == 200) {

                            val accessToken = response.body()!!.accessToken

                            val sharedPreferences = getSharedPreferences("AppPrefs", Context.MODE_PRIVATE)
                            sharedPreferences.edit()
                                .putString("ACCESS_TOKEN", accessToken)
                                .apply()

                            val intent = Intent(this@SignUpActivity, HomeActivity::class.java)
                            startActivity(intent)
                            finish()

                            Toast.makeText(this@SignUpActivity,
                                "Registration Successful!", Toast.LENGTH_SHORT).show()
                        } else {
                            Toast.makeText(this@SignUpActivity,
                                "Registration failed. Please try again.", Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        val errorMessage = when (response.code()) {
                            400 -> "Invalid request! Please check your input and try again."
                            403 -> "Unauthorized access! Please log in and try again."
                            500 -> "Server error! Please try again later."
                            else -> "Registration failed. Error code: ${response.code()}"
                        }
                        Toast.makeText(this@SignUpActivity,
                            errorMessage, Toast.LENGTH_LONG).show()
                    }
                }

                override fun onFailure(call: Call<UserResponse>, t: Throwable) {
                    Toast.makeText(
                        this@SignUpActivity,
                        "An error occurred: ${t.message ?: "Unable to connect to the server."}",
                        Toast.LENGTH_LONG
                    ).show()
                    Log.e(SignUpActivity::class.java.simpleName, "Error occurred", t)
                }
            })
        }
    }
}
