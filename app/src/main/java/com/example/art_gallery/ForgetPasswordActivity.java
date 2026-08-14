package com.example.art_gallery;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.art_gallery.common.Urls;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class ForgetPasswordActivity extends AppCompatActivity {

    EditText etUsername, etNewPassword, etConfirmPassword;
    Button btnChangePassword;
    ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forget_password);

        etUsername = findViewById(R.id.etForgetPasswordUsername);
        etNewPassword = findViewById(R.id.etForgetPasswordNewPassword);
        etConfirmPassword = findViewById(R.id.etForgetPasswordConfirmPassword);
        btnChangePassword = findViewById(R.id.btnForgotPasswordChangePasword);

        btnChangePassword.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String newPassword = etNewPassword.getText().toString().trim();
            String confirmPassword = etConfirmPassword.getText().toString().trim();

            if (username.isEmpty()) {
                etUsername.setError("Please enter Username");
            } else if (username.length() < 8) {
                etUsername.setError("Username must be at least 8 characters");
            } else if (newPassword.isEmpty()) {
                etNewPassword.setError("Please enter New Password");
            } else if (newPassword.length() < 8) {
                etNewPassword.setError("Password must be at least 8 characters");
            } else if (!confirmPassword.equals(newPassword)) {
                etConfirmPassword.setError("Password and confirm password do not match");
            } else {
                progressDialog = new ProgressDialog(ForgetPasswordActivity.this);
                progressDialog.setTitle("Forgot Password");
                progressDialog.setMessage("Please Wait");
                progressDialog.setCanceledOnTouchOutside(false);
                progressDialog.show();

                forgetPassword(username, newPassword);
            }
        });
    }

    private void forgetPassword(String username, String newPassword) {
        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("username", username);
        params.put("newpassword", newPassword);

        client.post(Urls.forgetPasswordAPI, params, new JsonHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                if (progressDialog != null && progressDialog.isShowing()) {
                    progressDialog.dismiss();
                }

                try {
                    String status = response.getString("success");
                    String message = response.getString("message");

                    if (status.equals("1")) {
                        Toast.makeText(ForgetPasswordActivity.this, message, Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(ForgetPasswordActivity.this, LoginActivity.class);
                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(ForgetPasswordActivity.this, message, Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    Log.e("ForgetPassword", "JSON Error", e);
                    Toast.makeText(ForgetPasswordActivity.this, "Response format error", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                if (progressDialog != null && progressDialog.isShowing()) {
                    progressDialog.dismiss();
                }
                Toast.makeText(ForgetPasswordActivity.this, "Server error: Could not change password", Toast.LENGTH_SHORT).show();
                if (throwable != null) {
                    Log.e("ForgetPassword", "Failure: " + throwable.getMessage());
                }
            }
        });
    }
}
