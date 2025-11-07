package com.example.fishious;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class Dispimg2 extends AppCompatActivity {
    ImageView iv;
    TextView tv1 ,tv2 ,tv3,tv4;
    Button increment , decrement ;
    TextView dispcount , txtcnt;
    int cnt=1;
    String code ,name , rate ,unit ,category,description ;
    int  totamt;
    static int qty;
    int img;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dispimg2);



            iv = findViewById(R.id.img2);

            tv1 = findViewById(R.id.txt_desc);
            tv2= findViewById(R.id.txt2);
            tv3 = findViewById(R.id.txt3);
            tv4 = findViewById(R.id.txt4);
            increment=findViewById(R.id.increment_btn);
            decrement = findViewById(R.id.decrement_btn);
            dispcount = findViewById(R.id.dispcount);

            dispcount.setText("1");
//            txtcnt = findViewById(R.id.textcount);
            Intent i = getIntent();
            img = i.getIntExtra("img",0);
             code = i.getStringExtra("code");
             name = i.getStringExtra("name");
            rate = i.getStringExtra("rate");
            unit = i.getStringExtra("unit");
            category = i.getStringExtra("category");
            description=i.getStringExtra("description");
            iv.setImageResource(img);
            tv1.setText(description);
            tv2.setText(""+name);
            tv3.setText("₹"+rate);
            tv4.setText(""+unit);
            increment.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if(cnt>=10)
                        cnt = 10;
                    else
                        cnt ++;
                    dispcount.setText(""+cnt);
                    qty = cnt;
                }
            });
            decrement.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if(cnt<=1 )
                        cnt =1;
                    else
                        cnt--;
                    dispcount.setText(""+cnt);
                    qty = cnt;
                }
            });


            totamt =  Integer.parseInt(rate)  * qty;
        }

    public void addtocart(View view) {

//        i.putExtra("code",code);
//        i.putExtra("name",name);
//        i.putExtra("rate",rate);
//        i.putExtra("unit",unit);
//        i.putExtra("category",category);
//        i.putExtra("qty",qty);
        int globalCnt = ((Globalclass) getApplication()).count;
        ((Globalclass) getApplication()).icode[globalCnt] = code;
        ((Globalclass) getApplication()).iname[globalCnt] = name;
        ((Globalclass) getApplication()).irate[globalCnt] = rate;
        ((Globalclass) getApplication()).iunit[globalCnt] = unit;
        ((Globalclass) getApplication()).tot_quty[globalCnt] = dispcount.getText().toString();
        ((Globalclass) getApplication()).amt[globalCnt] = String.valueOf(totamt);

        ((Globalclass) getApplication()).img[globalCnt] = img;

        ((Globalclass) getApplication()).icategory[globalCnt] = category;

        globalCnt++;

        ((Globalclass) getApplication()).count=globalCnt;


        Intent i = new Intent(Dispimg2.this, Cart.class);
        startActivity(i);
    }


}
