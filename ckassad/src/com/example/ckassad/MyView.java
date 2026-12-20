package com.example.ckassad;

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
import android.view.View;

public class MyView extends View {


	private Paint paint;
	private RectF r;

	public MyView(Context context) {
		super(context);
		r=new RectF(0,0,100,100);
		paint=new Paint(Paint.ANTI_ALIAS_FLAG);//抗拒齿
		
		
	} 

	@Override
	protected void onDraw(Canvas canvas) {
		// TODO 自动生成的方法存根
		super.onDraw(canvas);
		canvas.drawRGB(255, 0,0);
		canvas.drawRect(r,paint);
		//移动坐标系原点
		canvas.translate(100, 100);
		r=new RectF(0,0,100,100);
		canvas.scale(0.5f,0.5f);
		canvas.drawRect(r, paint);
		
		canvas.translate(200,0);
		canvas.rotate(30);
		canvas.drawRect(r, paint);
		
		canvas.translate(200, 0);
		canvas.skew(0.45f, 0.6f);
		canvas.drawRect(r, paint);
		
		
	}



}
