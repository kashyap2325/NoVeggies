package com.example.fishious;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

public class Login extends AppCompatActivity {
    EditText username;
    EditText password;
    Button btn;
//    String c_id[],c_name[] , c_address[],c_city[],c_email[],c_mobile[];
    Globalclass ob = new Globalclass();
//        String url = "http://192.168.0.101/fishious/login.php";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        username = findViewById(R.id.login_username);
        password = findViewById(R.id.login_password);

        btn = findViewById(R.id.loginButton);

        btn.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                try {
                    String ipurl = ob.ip + "login.php";
//                    Toast.makeText(Login.this, ipurl, Toast.LENGTH_SHORT).show();

                    String name = username.getText().toString();
                    String pass = password.getText().toString();

                    if (!name.equals("") && !pass.equals("")) {

                        URL url = new URL(ipurl);

//                        Toast.makeText(Login.this,iurl, Toast.LENGTH_SHORT).show();
                        StringRequest stringRequest = new StringRequest(Request.Method.POST, url.toString(),

                                new Response.Listener<String>() {

                                    @Override
                                    public void onResponse(String response) {

                                        String msg = response.substring(0, 7);

                                        if (msg.equals("Success")) {
                                            String[] result = response.split(",");

//                                            msg = "id" + result[1] + "name" + result[2] + "address " + result[3] + "city" + result[4] + "email" + result[5] + "mobile no" + result[6];
//                                            txt.setText(msg);

                                            ((Globalclass) getApplication()).c_id = result[1];
                                            ((Globalclass) getApplication()).c_name = result[2];
                                            ((Globalclass) getApplication()).c_address = result[3];
                                            ((Globalclass) getApplication()).c_city= result[4];
                                            ((Globalclass) getApplication()).c_email = result[5];
                                            ((Globalclass) getApplication()).c_mobil = result[6];


                                            Intent i = new Intent(Login.this, Menu.class);
                                            startActivity(i);
                                            finish();
//                                            Toast.makeText(Login.this, "login successful" + ob.c_name, Toast.LENGTH_LONG).show();

                                        } else
                                            Toast.makeText(Login.this, "Incorrect username or password", Toast.LENGTH_SHORT).show();
                                    }
                                }, new Response.ErrorListener() {
                            @Override
                            public void onErrorResponse(VolleyError error) {

                                Toast.makeText(Login.this, error.toString(), Toast.LENGTH_SHORT).show();
                            }

                        }) {
                            @Override
                            protected Map<String, String> getParams() throws AuthFailureError {
                                Map<String, String> data = new HashMap<>();
                                data.put("data1", name);
                                data.put("data2", pass);
                                return data;
                            }
                        };
                        RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
                        requestQueue.add(stringRequest);

                    } else {
                        Toast.makeText(Login.this, "empty field", Toast.LENGTH_SHORT).show();
                    }
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
    }


}