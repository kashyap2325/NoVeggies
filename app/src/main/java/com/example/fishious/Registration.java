package com.example.fishious;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class Registration extends AppCompatActivity {
    EditText et_username;
    EditText et_address;
    EditText et_city;
    EditText et_email;
    EditText et_mobile;
    EditText et_password;
    EditText et_confirmpassword;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);
        et_username = findViewById(R.id.et_username);
        et_address = findViewById(R.id.et_address);
        et_city = findViewById(R.id.et_city);
        et_email = findViewById(R.id.et_email);
        et_mobile = findViewById(R.id.et_mob);
        et_password=findViewById(R.id.et_pwd);
        et_confirmpassword=findViewById(R.id.et_conpwd);
    }
    public void registration(View view) {
        String username = et_username.getText().toString();
        String address = et_address.getText().toString();
        String city = et_city.getText().toString();
        String email = et_email.getText().toString();
        String mobile = et_mobile.getText().toString();
        String password = et_password.getText().toString();
//        Toast.makeText(Registration.this, username + address + city + email + mobile + password, Toast.LENGTH_SHORT).show();
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        String url = "http://192.168.0.101/fishious/registration.php";
        StringRequest stringRequest = new StringRequest(Request.Method.POST, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
//                        Toast.makeText(Registration.this,response, Toast.LENGTH_SHORT).show();
                        if(response.equals("Success")) {
                            Toast.makeText(Registration.this, "Successfull added", Toast.LENGTH_SHORT).show();
                        }
                        else {
                            Toast.makeText(Registration.this,response, Toast.LENGTH_SHORT).show();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(Registration.this, "That didn't work!"+error, Toast.LENGTH_SHORT).show();
            }
        }){
            protected Map<String, String> getParams(){
                Map<String, String> params = new HashMap<>();
                params.put("data1", username);
                params.put("data2", address);
                params.put("data3", city);
                params.put("data4", email);
                params.put("data5", mobile);
                params.put("data6", password);

                return params;

            }
        };
        queue.add(stringRequest);
    }



}