
package com.ekartfinal;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_login);

        Button login=findViewById(R.id.loginBtn);
        login.setOnClickListener(v->{
            getSharedPreferences("user",MODE_PRIVATE).edit().putBoolean("logged",true).apply();
            startActivity(new Intent(this, MainActivity.class));
        });
    }
}
