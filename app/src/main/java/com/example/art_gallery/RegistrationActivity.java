package com.example.art_gallery;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.art_gallery.common.Urls;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestHandle;
import com.loopj.android.http.RequestParams;

import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class RegistrationActivity extends AppCompatActivity {

    EditText etRegistrationName, etRegistrationMobileNo, etRegistrationEmailId, etRegistrationUsername, etRegistrationPassword, etRegistrationConfirmPassword;
    Button btnRegistrationRegister;
    ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registration);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            // Apply system bar insets to the container's padding instead of ScrollView
            // This keeps the ScrollView background truly full-screen
            View container = findViewById(R.id.registration_container);
            container.setPadding(
                    container.getPaddingLeft(),
                    systemBars.top + (int) (20 * getResources().getDisplayMetrics().density),
                    container.getPaddingRight(),
                    systemBars.bottom + (int) (60 * getResources().getDisplayMetrics().density)
            );
            return insets;
        });

        etRegistrationName = findViewById(R.id.etRegistrationName);
        etRegistrationMobileNo = findViewById(R.id.etRegistrationMobileNo);
        etRegistrationEmailId = findViewById(R.id.etRegistrationEmailId);
        etRegistrationUsername = findViewById(R.id.etRegistrationUsername);
        etRegistrationPassword = findViewById(R.id.etRegistrationPassword);
        etRegistrationConfirmPassword = findViewById(R.id.etRegistrationConfirmPassword);
        btnRegistrationRegister = findViewById(R.id.btnRegistrationRegister);

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                Intent i = new Intent(RegistrationActivity.this, LoginActivity.class);
                startActivity(i);
                finish();
            }
        });

        btnRegistrationRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etRegistrationName.getText().toString().trim();
                String mobile = etRegistrationMobileNo.getText().toString().trim();
                String email = etRegistrationEmailId.getText().toString().trim();
                String username = etRegistrationUsername.getText().toString().trim();
                String password = etRegistrationPassword.getText().toString().trim();
                String confirmPassword = etRegistrationConfirmPassword.getText().toString().trim();

                if (name.isEmpty()) {
                    etRegistrationName.setError("Please enter your Name");
                } else if (mobile.isEmpty()) {
                    etRegistrationMobileNo.setError("Please enter your Mobile Number");
                } else if (mobile.length() != 10) {
                    etRegistrationMobileNo.setError("Mobile Number must be 10 digits");
                } else if (email.isEmpty()) {
                    etRegistrationEmailId.setError("Please enter your Email Id");
                } else if (!email.contains("@") || !email.contains(".com")) {
                    etRegistrationEmailId.setError("Please enter valid Email Id");
                } else if (username.isEmpty()) {
                    etRegistrationUsername.setError("Please enter your Username ");
                } else if (username.length() < 8) {
                    etRegistrationUsername.setError("Username must be at least 8 characters");
                } else if (!username.matches(".*[A-Z].*")) {
                    etRegistrationUsername.setError("Username must have at least 1 uppercase letter");
                } else if (!username.matches(".*[a-z].*")) {
                    etRegistrationUsername.setError("Username must have at least 1 lowercase letter");
                } else if (!username.matches(".*[0-9].*")) {
                    etRegistrationUsername.setError("Username must have at least 1 digit");
                } else if (!username.matches(".*[!@#$%^&*].*")) {
                    etRegistrationUsername.setError("Username must have at least 1 special symbol");
                } else if (password.isEmpty()) {
                    etRegistrationPassword.setError("Please enter your Password ");
                } else if (password.length() < 8) {
                    etRegistrationPassword.setError("Password must be at least 8 characters");
                } else if (!password.matches(".*[A-Z].*")) {
                    etRegistrationPassword.setError("Password must have at least 1 uppercase letter");
                } else if (!password.matches(".*[a-z].*")) {
                    etRegistrationPassword.setError("Password must have at least 1 lowercase letter");
                } else if (!password.matches(".*[0-9].*")) {
                    etRegistrationPassword.setError("Password must have at least 1 digit");
                } else if (!password.matches(".*[!@#$%^&*].*")) {
                    etRegistrationPassword.setError("Password must have at least 1 special symbol");
                } else if (!password.equals(confirmPassword)) {
                    etRegistrationConfirmPassword.setError("Password and confirm password are not same");
                } else {
                    progressDialog = new ProgressDialog(RegistrationActivity.this);
                    progressDialog.setTitle("Registration");
                    progressDialog.setMessage("Please Wait");
                    progressDialog.show();
                    registerUser(name, mobile, email, username, password);
                }
            }
        });
    }

    private void registerUser(String name, String mobile, String email, String username, String password) {
        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("name", name);
        params.put("mobileno", mobile);
        params.put("emailid", email);
        params.put("username", username);
        params.put("password", password);

        client.post(Urls.registerUserAPI, params, new JsonHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                if (progressDialog != null && progressDialog.isShowing()) {
                    progressDialog.dismiss();
                }

                if (response != null) {
                    try {
                        if (response.has("success")) {
                            String status = response.getString("success");
                            if (status.equals("1")) {
                                Toast.makeText(RegistrationActivity.this, "Registration successful", Toast.LENGTH_SHORT).show();
                                Intent intent = new Intent(RegistrationActivity.this, HomeActivity.class);
                                startActivity(intent);
                                finish();
                            } else {
                                String errorMessage = response.optString("message", "Registration failed");
                                Toast.makeText(RegistrationActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Toast.makeText(RegistrationActivity.this, "Invalid response format", Toast.LENGTH_SHORT).show();
                        }
                    } catch (JSONException e) {
                        Log.e("RegisterUser", "JSON Parsing error", e);
                        Toast.makeText(RegistrationActivity.this, "Response parsing error", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(RegistrationActivity.this, "Received empty response from server", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                if (progressDialog != null && progressDialog.isShowing()) {
                    progressDialog.dismiss();
                }
                Toast.makeText(RegistrationActivity.this, "Server could not connect", Toast.LENGTH_SHORT).show();
                if (throwable != null) {
                    Log.e("RegisterUser", "Error: " + throwable.getMessage());
                }
            }
        });
    }

    /* onBackPressed is handled by OnBackPressedDispatcher in onCreate */
}