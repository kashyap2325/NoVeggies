package com.example.fishious;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOError;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class DispImg extends AppCompatActivity {
RecyclerView recyclerView;
RecyclerViewAdapter recyclerViewAdapter;
RecyclerView.LayoutManager layoutManager;
String icode[] , iname[],irate[], iunit[] ,iimage[], icategory[],idescription[];
int imgid[];
Globalclass ob = new Globalclass();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_disp_img);
        recyclerView = findViewById(R.id.recyclerView);
      layoutManager = new GridLayoutManager(this,2);
        recyclerView.setLayoutManager(layoutManager);

        String ipurl = ob.ip+"read.php";

        new FetchDataTask().execute();

        }//oncrea

    private class  FetchDataTask extends AsyncTask<Void,Void,String>{


        @Override
        protected String doInBackground(Void... voids)
        {
            try {
                String ipurl = ob.ip+"read.php";

                URL url = new URL(ipurl);

                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                InputStream inputStream = connection.getInputStream();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                StringBuilder stringBuilder = new StringBuilder();
                String line;
                while ((line = bufferedReader.readLine()) != null){
                    stringBuilder.append(line).append("\n");
                }
                bufferedReader.close();
                inputStream.close();
                connection.disconnect();
                return stringBuilder.toString();
            }catch (IOException e){
                Toast.makeText(DispImg.this, ""+e,Toast.LENGTH_LONG).show();
                e.printStackTrace();
                return null;
            }

        }

        @Override
        protected void onPostExecute(String result)
        {
            try {
                JSONArray jsonArray = new JSONArray(result);
                String arr[] = new String[jsonArray.length()];
                icode = new String[jsonArray.length()];
                iname = new String[jsonArray.length()];
                irate = new String[jsonArray.length()];
                iunit = new String[jsonArray.length()];
                iimage = new String[jsonArray.length()];
                icategory = new String[jsonArray.length()];
                idescription= new String[jsonArray.length()];

                imgid=new int[jsonArray.length()];
//                Toast.makeText(DispImg.this,""+jsonArray.length(), Toast.LENGTH_SHORT).show();
                for (int i=0 ; i < jsonArray.length();i++){
                    JSONObject jsonObaject = jsonArray.getJSONObject(i);
                    String code = jsonObaject.getString("icode");
                    String name = jsonObaject.getString("i_name");
                    String rate = jsonObaject.getString("i_rate");
                    String  unit = jsonObaject.getString("i_unit");
                    String image = jsonObaject.getString("i_image");
                    String category = jsonObaject.getString("i_category");
                    String description = jsonObaject.getString("i_description");


                    icode[i]=code;
                    iname[i]=name;
                    irate[i]=rate;
                    iunit[i]=unit;
                    iimage[i]=image;
                    icategory[i]=category;
                    idescription[i]=description;
                    int sid=getResources().getIdentifier(image,"drawable",getPackageName());
                    imgid[i]=sid;
                    arr[i]=code+"-"+name+"-"+rate+"-"+unit+ "-"+"-"+image+ "-"+"-"+category+ "-"+description+"-"+imgid[i];
                }
                recyclerViewAdapter=new RecyclerViewAdapter(DispImg.this, icode,imgid,iname,irate,iunit,icategory,idescription);
                recyclerView.setAdapter(recyclerViewAdapter);
                recyclerView.setHasFixedSize(true);
                Log.d("AdapterData", "ItemCount: " + recyclerViewAdapter.getItemCount());

            }catch (JSONException e ){
                Toast.makeText(DispImg.this, ""+e,Toast.LENGTH_LONG).show();
                e.printStackTrace();
            }
        }
    }
}   //class over