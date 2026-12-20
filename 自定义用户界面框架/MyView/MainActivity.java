package com.example.test;


import android.os.Bundle;
import android.app.Activity;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Menu;
import android.view.Window;
import android.view.WindowManager;

public class MainActivity extends Activity {

	private MyView myView;
	public static float scrW,scrH;
	
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //myView=new MyView(this);
        //setContentView(myView);
        //去除标题栏
ActionBar actionBar = getSupportActionBar();
if(actionBar !=null){
    actionBar.hide();
}

supportRequestWindowFeature(Window.FEATURE_NO_TITLE);
        this.requestWindowFeature(Window.FEATURE_NO_TITLE);
        //去除消息栏
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, 
        		WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getWH();
        setContentView(R.layout.activity_main); 
    }
    
    //获取全屏后的宽高
    public void getWH(){
    	DisplayMetrics dm=this.getResources().getDisplayMetrics();
    	scrW = dm.widthPixels;
    	scrH = dm.heightPixels;
    	Log.v("w:",""+scrW);
    	Log.v("h:",""+scrH);
    }
}
