package com.example.fishious;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.text.format.Formatter;
import android.view.View;
import android.widget.TextView;

public class Menu extends AppCompatActivity {
TextView tv , tvip;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);
        tv = findViewById(R.id.txt_menu);
        tvip = findViewById(R.id.txtipaddress);
        tv.setText(((Globalclass) this.getApplication()).c_id );
        tv.append("Welcome "+((Globalclass) this.getApplication()).c_name );

}

    public void orderstatus(View view) {
    }

    public void oredernow(View view) {
        Intent i = new Intent(Menu.this, DispImg.class);
        startActivity(i);
        ;
    }

    public void history(View view) {
    }

    public void logout(View view) {
    }
}