package com.example.test;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.view.KeyEvent;
import android.view.View;
import com.hbsi.game.ball;

public class MyView extends View{
	private ball ball;

	public MyView(Context context){
		super(context);
		
		Bitmap bitmap=BitmapFactory.decodeResource(getResources(),R.drawable.ball);
		ball = new ball(bitmap,200,50);
	}
	protected void onDraw(Canvas canvas){
		super.onDraw(canvas);
		ball.paint(canvas);
	}
	@Override
	public boolean onKeyDown(int keyCode, KeyEvent event) {
		// TODO 自动生成的方法存根
		super.onKeyDown(keyCode, event);
		
		return true;
	}
}
