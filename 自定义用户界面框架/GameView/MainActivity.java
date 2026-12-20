package com.simple.zhangn.surfaceview;

import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private GameView view;
    private float scrW;
    private float scrH;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //去除标题栏
        supportRequestWindowFeature(Window.FEATURE_NO_TITLE);
        //去除消息栏
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getWH();

        view = new GameView(this);
        setContentView(view);
    }

    public void getWH() {
        DisplayMetrics dm = this.getResources().getDisplayMetrics();
        scrW = dm.widthPixels;
        scrH = dm.heightPixels;
        Log.v("w:", "" + scrW);
        Log.v("h:", "" + scrH);
    }
}