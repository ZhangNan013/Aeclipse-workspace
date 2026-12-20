package com.example.texttest;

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
import android.util.Log;
import android.view.View;

public class MyView extends View {

	
	

	private Paint paint;
	public MyView(Context context) {
		super(context);
		paint=new Paint(Paint.ANTI_ALIAS_FLAG);
		
			}        
	@Override
	protected void onDraw(Canvas canvas) {
		// TODO 自动生成的方法存根
		paint.setTextSize(40);
		canvas.drawText("score", 320+40,40, paint);
		canvas.drawLine(50, 80, 200, 80, paint);
		
		
	}



}
