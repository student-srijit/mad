
package com.example.lab5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Signin extends AppCompatActivity {

    EditText username, password;
    Button login;

    String savedEmail, savedPassword;
    int attempts = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signin);

        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        login = findViewById(R.id.login);

        savedEmail = getIntent().getStringExtra("email");
        savedPassword = getIntent().getStringExtra("userpwd");

        login.setOnClickListener(v -> {

            String email = username.getText().toString().trim();
            String pass = password.getText().toString();

            if (email.equals(savedEmail) &&
                    pass.equals(savedPassword)) {

                Intent intent = new Intent(Signin.this, Welcome.class);
                intent.putExtra("email", email);
                startActivity(intent);
                finish();

            } else {

                attempts++;

                if (attempts >= 3) {
                    login.setEnabled(false);
                    Toast.makeText(this,
                            "3 attempts failed. Login disabled.",
                            Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(this,
                            "Invalid details. Attempts left: " + (3 - attempts),
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
