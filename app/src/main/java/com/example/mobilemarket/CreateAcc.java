package com.example.mobilemarket;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

public class CreateAcc extends AppCompatActivity {

    private EditText etCreateUsername, etEmail, etCreatePassword;
    private Button btnCreate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.create_acc);

        etCreateUsername = findViewById(R.id.etCreateUsername);
        etEmail = findViewById(R.id.etEmail);
        etCreatePassword = findViewById(R.id.etCreatePassword);
        btnCreate = findViewById(R.id.btnCreate);

        btnCreate.setOnClickListener(v -> {
            String username = etCreateUsername.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etCreatePassword.getText().toString().trim();

            Log.d("CreateAcc", "Username: " + username);
            Log.d("CreateAcc", "Email: " + email);
            Log.d("CreateAcc", "Password: " + password);

            if (TextUtils.isEmpty(username) || TextUtils.isEmpty(email) || TextUtils.isEmpty(password)) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            registerUser(username, email, password);
        });
    }

    private void registerUser(String username, String email, String password) {
        String url = "https://lamp.ms.wits.ac.za/home/s2859841/register.php";

        JSONObject requestData = new JSONObject();
        try {
            requestData.put("username", username);
            requestData.put("email", email);
            requestData.put("password", password);
        } catch (JSONException e) {
            e.printStackTrace();
            Toast.makeText(this, "JSON encoding failed", Toast.LENGTH_SHORT).show();
            return;
        }

        RequestQueue queue = Volley.newRequestQueue(this);

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.POST, url, requestData,
                response -> {
                    try {
                        boolean success = response.getBoolean("success");
                        String message = response.getString("message");

                        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();

                        if (success) {
                            finish(); // Return to login screen
                        }

                    } catch (JSONException e) {
                        Toast.makeText(this, "Invalid response from server", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Network error: " + error.toString(), Toast.LENGTH_LONG).show()
        );

        queue.add(request);
    }
}
