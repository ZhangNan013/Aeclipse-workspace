package com.example.list;

import android.R.string;
import android.os.Bundle;
import android.app.Activity;
import android.view.Menu;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }


  TextView tView=(TextView) arg1;
  String tstring=tView.getText().toString();
  if(string.contains(tstring))
  {
	  string.remove(tstring);
    }
    
}
