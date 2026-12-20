package com.hbsi.game;

import android.graphics.Bitmap;
import android.graphics.Canvas;

public class ball {
	private float x,y;
    private Bitmap bitmap;
    //构造函数
    public ball(Bitmap bitmap, float x, float y){
        this.x=x;
        this.y=y;
        this.bitmap = bitmap;
    }
    //方法
    public void moveX(float dx){
        x+=dx;
    }
    public void moveY(float dy){
        y+=dy;
    }
    public void paint(Canvas canvas){
        canvas.drawBitmap(bitmap,x-bitmap.getWidth()/2,y-bitmap.getHeight()/2, null);
    }

}
