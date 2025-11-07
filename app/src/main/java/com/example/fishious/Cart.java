package com.example.fishious;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import java.util.ArrayList;


public class Cart extends AppCompatActivity {
    String code ,name , rate ,unit ,category , amt;
    String qty;


    int img;
    String icode,iname,iunit,icategory,irate,itotal;
    String iqty;
    int globalCnt;
    RecyclerView cartview;
    Cartadapter cartAdapter;
    RecyclerView.LayoutManager layoutManager;
    private com.example.fishious.Cartadapter Cartadapter;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);
        cartview = findViewById(R.id.recyclerView1);



        layoutManager = new LinearLayoutManager(Cart.this, LinearLayoutManager.HORIZONTAL, false);

        cartview.setLayoutManager(layoutManager);
        carthandle();


//        int globalCnt = ((Globalclass) getApplication()).count;
//        Intent i = getIntent();
//        img =  ((Globalclass) getApplication()).img[globalCnt];
//        code = ((Globalclass) getApplication()).icode[globalCnt] ;
//        name = ((Globalclass) getApplication()).iname[globalCnt] ;
//
//        unit = ((Globalclass) getApplication()).iunit[globalCnt] ;
//        rate = ((Globalclass) getApplication()).irate[globalCnt] ;
//        qty = ((Globalclass) getApplication()).tot_quty[globalCnt];
//        amt = ((Globalclass) getApplication()).amt[globalCnt];
//        category = ((Globalclass) getApplication()).icategory[globalCnt] ;
//
//        Toast.makeText(Cart.this,"id "+code +"name "+ name +"rate "+ rate+"unit "+ unit+"category "+category+"qty "+qty+  "amount " + amt, Toast.LENGTH_LONG).show();

    }
    public void carthandle()
    {
        cartAdapter = new Cartadapter(Cart.this,
                ((Globalclass)getApplication()).img,
                ((Globalclass)getApplication()).icode,
                ((Globalclass)getApplication()).iname,
                ((Globalclass)getApplication()).iunit,
                ((Globalclass)getApplication()).icategory,
                ((Globalclass)getApplication()).irate,
                ((Globalclass)getApplication()).tot_quty,
                ((Globalclass)getApplication()).amt,
                ((Globalclass)getApplication()).count );

        cartview.setAdapter(cartAdapter);

        cartview.setHasFixedSize(true);


    }

    public void back(View view) {
        Intent i = new Intent(Cart.this, DispImg.class);
        startActivity(i);
    }
}