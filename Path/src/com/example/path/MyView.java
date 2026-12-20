package com.example.path;

import java.util.Random;

import android.R.color;
import android.R.integer;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader.TileMode;
import android.graphics.Picture;
import android.graphics.Shader;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo.RangeInfo;

public class MyView extends View {


	private Paint paint;
	private Random random;
	private Path path;

	public MyView(Context context) {
		super(context);
		paint=new Paint(Paint.ANTI_ALIAS_FLAG);
		paint.setColor(Color.GREEN);
		paint.setStyle(Style.STROKE);
		paint.setStrokeWidth(5);
		random=new Random();
		
		
	} 

	@Override
	protected void onDraw(Canvas canvas) {
		// TODO 自动生成的方法存根
		super.onDraw(canvas);
		canvas.drawColor(Color.WHITE);
		path = new Path();
		path.moveTo(0, 0);
		 
		for (int i = 0; i < 30; i++) {
			
			path.lineTo((i+1)*20, random.nextInt(90)+10);
			
		}
		PathEffect pathEffect=new CornerPathEffect(30);
		paint.setPathEffect(pathEffect);
		canvas.drawPath(path,paint);
		//重绘
		invalidate();	
	}



}
