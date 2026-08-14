package com.example.art_gallery;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.art_gallery.common.Urls;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class EditProfileActivity extends AppCompatActivity {

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    TextView tvEditProfileLogout;
    ImageView ivEditProfilePhoto;
    EditText etEditProfileName, etEditProfileMobileNo, etEditProfileEmailId, etEditProfileUsername, etEditProfilePassword;
    ProgressDialog progressDialog;
    Button btnDeleteAccount;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        tvEditProfileLogout = findViewById(R.id.tvEditProfileLogout);
        etEditProfileName = findViewById(R.id.etEditProfileName);
        etEditProfileMobileNo = findViewById(R.id.etEditProfileMobileNo);
        etEditProfileEmailId = findViewById(R.id.etEditProfileEmail);
        etEditProfileUsername = findViewById(R.id.etMyProfileUsername);
        etEditProfilePassword = findViewById(R.id.etMyProfilePassword);
        btnDeleteAccount = findViewById(R.id.btnDeleteAccount);

        preferences = PreferenceManager.getDefaultSharedPreferences(EditProfileActivity.this);
        editor = preferences.edit();

        tvEditProfileLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder ad =new AlertDialog.Builder(EditProfileActivity.this);
                ad.setTitle("Logout");
                ad.setMessage("Are you want to Logout");
                ad.setPositiveButton("cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.cancel();
                    }
                }).show().create();

                ad.setNegativeButton("Logout", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        editor.putBoolean("isLogin",false);
                        editor.clear();
                        editor.apply();

                        Intent i = new Intent(EditProfileActivity.this, LoginActivity.class);
                        startActivity(i);
                        finishAffinity();
                    }
                }).show().create();
            }
        });

        btnDeleteAccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                progressDialog = new ProgressDialog(EditProfileActivity.this);
                progressDialog.setTitle("Account Delete");
                progressDialog.setMessage("Please Wait");
                progressDialog.setCanceledOnTouchOutside(true);
                progressDialog.show();

                deleteAccout();
            }
        });
    }

    private void deleteAccout() {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("username",preferences.getString("username",""));

        client.post(Urls.deleteAccountAPI,params,new JsonHttpResponseHandler(){

            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                super.onSuccess(statusCode, headers, response);
                progressDialog.dismiss();

                try {
                    String status = response.getString("success");
                    String message = response.getString("message");

                    if(status.equals("1"))
                    {
                        Toast.makeText(EditProfileActivity.this, message, Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(EditProfileActivity.this, LoginActivity.class);
                        editor.putBoolean("isLogin",false).commit();
                        startActivity(intent);
                        finish();
                    }
                    else
                    {
                        Toast.makeText(EditProfileActivity.this, message, Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                super.onFailure(statusCode, headers, throwable, errorResponse);
                Toast.makeText(EditProfileActivity.this, "Server  Error", Toast.LENGTH_SHORT).show();
                progressDialog.dismiss();
            }
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        progressDialog = new ProgressDialog(EditProfileActivity.this);
        progressDialog.setTitle("Edit Profile");
        progressDialog.setMessage("Please Wait");
        progressDialog.setCanceledOnTouchOutside(true);
        progressDialog.show();

        getMyDetails();
    }

    private void getMyDetails() {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("username",preferences.getString("username",""));

        client.post(Urls.getMyDetailsAPI,params,new JsonHttpResponseHandler()
        {
            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                super.onSuccess(statusCode, headers, response);
                progressDialog.dismiss();

                try {
                    JSONArray jsonArray = response.getJSONArray("getMyDetails");

                    for (int i=0;i<jsonArray.length();i++)
                    {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);

                        String strId = jsonObject.getString("id");
                        String strName = jsonObject.getString("name");
                        String strMobileNo = jsonObject.getString("mobileno");
                        String strEmailId = jsonObject.getString("emailid");
                        String strUsername = jsonObject.getString("username");
                        String strPassword = jsonObject.getString("password");

                        etEditProfileName.setText(strName);
                        etEditProfileMobileNo.setText(strMobileNo);
                        etEditProfileEmailId.setText(strEmailId);
                        etEditProfileUsername.setText(strUsername);
                        etEditProfilePassword.setText(strPassword);
                    }
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                super.onFailure(statusCode, headers, throwable, errorResponse);
                progressDialog.dismiss();
                Toast.makeText(EditProfileActivity.this, "Server Issue ", Toast.LENGTH_SHORT).show();
            }
        });
    }
}