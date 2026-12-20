package com.example.test;

import android.R.color;
import android.R.integer;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader.TileMode;
import android.graphics.Picture;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;

public class MyView extends View implements OnClickListener{
	private int num;
	private Rect rect;
	private Paint paint;
	public MyView(Context context, AttributeSet vAttributeSet){
		super(context);
		num = 0;
		rect = new Rect();
		paint = new Paint(Paint.ANTI_ALIAS_FLAG);
		paint.setColor(Color.YELLOW);
		paint.setTextSize(60);
		this.setOnClickListener(this);
	}
//	public MyView(Context context) {
//		super(context);
//		num = 0;
//		rect = new Rect();
//		paint = new Paint(Paint.ANTI_ALIAS_FLAG);
//		paint.setColor(Color.YELLOW);
//		paint.setTextSize(60);
//		this.setOnClickListener(this);
//	}        
	@Override
	protected void onDraw(Canvas canvas) {
		// TODO 自动生成的方法存根
		super.onDraw(canvas);
		canvas.drawColor(Color.BLUE);
		String string = String.valueOf(num);
		paint.getTextBounds(string, 0, string.length(), rect);
		canvas.drawText(string, getWidth()/2-rect.width()/2,
				getHeight()/2+rect.height()/2, paint);
		
//		try {
//			Thread.sleep(1000);
//		} catch (InterruptedException e) {
//			// TODO 自动生成的 catch 块
//			e.printStackTrace();
//		}
//		num++;
//		invalidate();
		//Log.v("h", String.valueOf(rect.height()));
	}
	
	public void onClick(View arg0) {
		// TODO 自动生成的方法存根
		num++;
		invalidate();
	}



}
