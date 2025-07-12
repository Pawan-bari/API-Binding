package com.api1.view;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.PrivateKey;
import java.util.Locale.Category;

import com.api1.controller.controller;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class page extends Application {
controller ct = new controller();
String imageUrl;
    @Override
    public void start(Stage myStage) throws Exception {
        
        Text tx = new Text("Api Binding ");
        tx.setFont(new Font(50));
        


        TextField textField = new TextField();
        textField.setPromptText("Category of Image");
        textField.setMaxWidth(500);
        ImageView iiv = new ImageView();
        iiv.setFitHeight(500);
        iiv.setPreserveRatio(true);
        Button bt = new Button("Search");
        bt.setOnAction(event -> {
            String imageUrl = ct.getimageurl(textField.getText());
            iiv.setImage(new Image(imageUrl));
            
                       


        });
        
        VBox vb = new VBox(50,tx,textField,bt,iiv);
        vb.setPadding(new Insets(50,50,50,50));
        vb.setAlignment(Pos.CENTER);
        ScrollPane sp = new ScrollPane();
        sp.setContent(vb);
        sp.setPadding(new Insets(50,50,50,50));
        
        GridPane gp = new GridPane();
        gp.add(sp, 1000, 800);
        gp.setAlignment(Pos.CENTER);
        
       Scene sc = new Scene(gp,1000,800);
       myStage.setScene(sc); 
        myStage.setTitle("Api Binding example");
        myStage.show();
    }
   

   }
