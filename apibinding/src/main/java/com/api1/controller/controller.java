package com.api1.controller;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Locale.Category;

import org.json.JSONObject;

import com.api1.view.page;

import netscape.javascript.JSObject;

public class controller {
     public String getimageurl(String Category){   
        
    
     String link = "https://api.unsplash.com/photos/random?client_id=WCYt5MdsCXQxd3iZbXWBlOIZgRRXC7kpGwnpsUpw2hQ&query=" + Category ;
     String imageUrl;
    try {
        URL url = new URL(link);
        HttpURLConnection httpURLConnection = (HttpURLConnection)url.openConnection();
        httpURLConnection.setRequestMethod("GET");
    BufferedReader br = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                String line = br.readLine();
               StringBuilder reponse = new StringBuilder();

                while (line != null) {
            reponse.append(line);
            line = br.readLine();
            
        }
        //System.out.println(reponse);
        JSONObject jb = new JSONObject(reponse.toString());
        imageUrl =  jb.getJSONObject("urls").getString("raw");
        return imageUrl;
     } catch (Exception e) {
       
    }  
    return null;  
}
    
}
