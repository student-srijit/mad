package com.example.lab5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Signup extends AppCompatActivity {

    EditText username, password;
    Button signup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        signup = findViewById(R.id.signup);

        signup.setOnClickListener(v -> {

            String email = username.getText().toString().trim();
            String pass = password.getText().toString();

            if (email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Enter all details",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            boolean valid =
                    pass.length() >= 8 &&
                            pass.matches(".*[a-z].*") &&
                            pass.matches(".*[A-Z].*") &&
                            pass.matches(".*[0-9].*") &&
                            pass.matches(".*[@#$%^&*(){},.;/].*");

            if (valid) {

                Intent intent = new Intent(Signup.this, Signin.class);
                intent.putExtra("email", email);
                intent.putExtra("userpwd", pass);
                startActivity(intent);

            } else {
                Toast.makeText(this,
                        "Password needs 8 characters, uppercase, lowercase, number and special character",
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}
