package com.example.test2;

import android.R.integer;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

public class MyView extends View {

	private Paint paint;
	private int x;
	public MyView(Context context) {
		super(context);
		// TODO 自动生成的构造函数存根
	
		paint=new Paint(paint.ANTI_ALIAS_FLAG);//抗锯齿
		paint.setColor(Color.BLACK);
	}

	@Override
	protected void onDraw(Canvas canvas) {
		// TODO 自动生成的方法存根
		super.onDraw(canvas);
		
		canvas.drawCircle(50, 50, 30, paint);
		
		//重绘方法
		invalidate();
		//postInvalidate();
		
		
		
	}
	
}
