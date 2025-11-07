package com.example.fishious;

import android.app.Application;
import android.net.wifi.WifiManager;

//import java.util.Formatter;
import android.text.format.Formatter;

public class Globalclass extends Application {
    String icode[] = new String[20];
    String iname[] = new String[20];
    String irate[] = new String[20];
    String iunit[] = new String[20];
    String icategory[] = new String[20];
    String idescription[] = new String[20];
    String amt[] = new String[20];
    String tot_quty[] = new String[20];
    int img[] = new int[20];


    String c_id;
    String c_name;
    String c_address;
    String c_city;
    String c_email;
    String c_mobil;

    public String ip ="http://192.168.0.101/fishious/";
    int count;
//    WifiManager wifiManger = (WifiManager) getApplicationContext().getSystemService(WIFI_SERVICE);
//    String ipAddress = Formatter.formatIpAddress(wifiManger.getConnectionInfo().getIpAddress());
}
