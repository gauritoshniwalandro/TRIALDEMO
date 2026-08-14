package com.example.art_gallery;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.Log;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.art_gallery.common.Urls;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class LoginActivity extends AppCompatActivity {
    EditText etLoginUsername , etLoginPassword;
    CheckBox cbLoginShowHidePassword;
    Button btnLoginLogin;
    TextView tvLoginNewUser,tvLoginForgetPassword;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;
    ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        preferences = PreferenceManager.getDefaultSharedPreferences(LoginActivity.this);
        editor = preferences.edit();

        if(preferences.getBoolean("isLogin",false))
        {
            Intent i = new Intent(LoginActivity.this, HomeActivity.class);
            startActivity(i);
            finish();
        }

        Toast.makeText(this, "Login Page", Toast.LENGTH_SHORT).show();

        etLoginUsername = findViewById(R.id.etLoginUsername);
        etLoginPassword = findViewById(R.id.etLoginPassword);
        cbLoginShowHidePassword = findViewById(R.id.cbLoginShowHidePassword);
        btnLoginLogin = findViewById(R.id.btnLoginLogin);
        tvLoginNewUser = findViewById(R.id.tvLoginNewUser);
        tvLoginForgetPassword = findViewById(R.id.tvLoginForgetPassword);

        cbLoginShowHidePassword.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if(isChecked)
                {
                    etLoginPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                }
                else
                {
                    etLoginPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
            }
        });

        btnLoginLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(etLoginUsername.getText().toString().isEmpty())
                {
                    etLoginUsername.setError("Please Enter Your UserName");
                }

                else if(etLoginUsername.getText().toString().length()<8)
                {
                    etLoginUsername.setError("Username Must be more than 8");
                }

                else if (etLoginPassword.getText().toString().isEmpty())
                {
                    etLoginPassword.setError("Please Enter Password");
                }

                else if(etLoginPassword.getText().toString().length()<8)
                {
                    etLoginPassword.setError("Password Must be More than 8");
                }

                else if(!etLoginUsername.getText().toString().matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?]).{8,}$"))
                {
                    etLoginUsername.setError("Username must contain at least 1 uppercase letter, 1 lowercase letter, and 1 special character");
                }

                else if(!etLoginPassword.getText().toString().matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?]).{8,}$"))
                {
                    etLoginPassword.setError("Username must contain at least 1 uppercase letter, 1 lowercase letter, and 1 special character");
                }

                else
                {
                    progressDialog = new ProgressDialog(LoginActivity.this);
                    progressDialog.setTitle("Login");
                    progressDialog.setMessage("Please Wait");
                    progressDialog.setCanceledOnTouchOutside(true);
                    progressDialog.show();

                    loginUser();

                }
            }
        });

        tvLoginNewUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(LoginActivity.this, RegistrationActivity.class);
                startActivity(i);
            }
        });

        tvLoginForgetPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(LoginActivity.this,ForgetPasswordActivity.class);
                startActivity(i);
            }
        });
    }

    private void loginUser() {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("username",etLoginUsername.getText().toString());
        params.put("password",etLoginPassword.getText().toString());

        client.post(Urls.loginUserAPI,params,new JsonHttpResponseHandler()
                {
                    @Override
                    public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                        if (progressDialog != null && progressDialog.isShowing()) {
                            progressDialog.dismiss();
                        }

                        if (response != null) {
                            try {
                                if (response.has("success")) {
                                    String status = response.getString("success");
                                    String message = response.optString("message", "Login failed");

                                    if (status.equals("1")) {
                                        Toast.makeText(LoginActivity.this, "Login Successfully", Toast.LENGTH_SHORT).show();
                                        Intent in = new Intent(LoginActivity.this, HomeActivity.class);
                                        editor.putBoolean("isLogin", true).commit();
                                        editor.putString("username",etLoginUsername.getText().toString()).commit();
                                        startActivity(in);
                                        finishAffinity();
                                    } else {
                                        Toast.makeText(LoginActivity.this, message, Toast.LENGTH_SHORT).show();
                                    }
                                } else {
                                    Toast.makeText(LoginActivity.this, "Invalid response format", Toast.LENGTH_SHORT).show();
                                }
                            } catch (JSONException e) {
                                Log.e("LoginUser", "JSON Parsing error", e);
                                Toast.makeText(LoginActivity.this, "Response parsing error", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Toast.makeText(LoginActivity.this, "Received empty response from server", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                        if (progressDialog != null && progressDialog.isShowing()) {
                            progressDialog.dismiss();
                        }
                        Toast.makeText(LoginActivity.this, "Server Error", Toast.LENGTH_SHORT).show();
                        if (throwable != null) {
                            Log.e("LoginUser", "Error: " + throwable.getMessage());
                        }
                    }
                }
        );
    }
}