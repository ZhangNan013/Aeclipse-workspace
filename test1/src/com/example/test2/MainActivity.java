package com.example.test2;

import android.os.Bundle;
import android.app.Activity;
import android.util.Log;
import android.view.Menu;
import android.view.View;

public class MainActivity extends Activity {

    private MyView2 myView;


	@Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //myView=new MyView2(this,null);
        setContentView(R.layout.activity_main);
       
    }


   
   
    
}
