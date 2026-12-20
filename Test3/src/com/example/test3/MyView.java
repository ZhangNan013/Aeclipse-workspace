package com.example.test3;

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
	public MyView(Context context) {
		super(context);
		// TODO 自动生成的构造函数存根
		paint=new Paint(Paint.ANTI_ALIAS_FLAG);//抗锯齿
		paint.setColor(Color.BLUE);
		paint.setStyle(Style.STROKE);	//边缘
		paint.setStrokeWidth(2);
	}        
	@Override
	protected void onDraw(Canvas canvas) {
		// TODO 自动生成的方法存根
		super.onDraw(canvas);
		//绘制边缘
		canvas.drawCircle(30, 30, 20, paint);
		canvas.drawRect(10, 60, 50, 100, paint);
		canvas.drawRect(10, 60+50, 50, 140, paint);
		RectF rect=new RectF(10,140+10,50,140+30);
		canvas.drawRoundRect(rect, 10, 10, paint);
		RectF oval=new RectF(10,170+10,50,180+30);
		canvas.drawOval(oval, paint);
		Path path=new Path();
		path.moveTo(30, 210+10);
		path.lineTo(10, 220+30);
		path.lineTo(50, 220+30);
		path.lineTo(30, 210+10);
		canvas.drawPath(path, paint);

		//绘制填充
		paint.setStyle(Style.FILL);
		paint.setColor(Color.RED);
		canvas.drawCircle(30+20*2+10, 30, 20, paint);
		canvas.drawRect(60, 60, 100, 100, paint);
		canvas.drawRect(60, 60+50, 100, 140, paint);
		rect=new RectF(60,140+10,100,140+30);
		canvas.drawRoundRect(rect, 10, 10, paint);
		oval=new RectF(60,170+10,100,180+30);
		canvas.drawOval(oval, paint);
		 path=new Path();
		path.moveTo(30, 210+10);
		path.lineTo(10, 220+30);
		path.lineTo(50, 220+30);
		path.lineTo(30, 210+10);
		canvas.drawPath(path, paint);


		//绘制阴影
		int[] colors={Color.RED,Color.YELLOW,Color.GREEN,Color.BLUE};
		Shader shader=new LinearGradient(20, 50, 50, 100, colors, null, TileMode.REPEAT);
		paint.setShader(shader);
		canvas.drawCircle(30+20*2+10+20*2+10, 30, 20, paint);
		canvas.drawRect(110, 60, 150, 100, paint);
		canvas.drawRect(110, 60+50, 150, 140, paint);
		rect=new RectF(110,140+10,150,140+30);
		canvas.drawRoundRect(rect, 10, 10, paint);
		oval=new RectF(110,170+10,150,180+30);
		canvas.drawOval(oval, paint);
	}



}
