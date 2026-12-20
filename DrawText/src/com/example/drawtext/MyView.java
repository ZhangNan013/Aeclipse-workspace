package com.example.drawtext;

import java.util.Random;

import android.R.color;
import android.R.integer;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.Path.Direction;
import android.graphics.PathEffect;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader.TileMode;
import android.graphics.Picture;
import android.graphics.Shader;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo.RangeInfo;

public class MyView extends View {


//	private Paint paint;
//	private Path path;

	private Bitmap hmbb;
	
	public MyView(Context context) {
		super(context);
//		paint=new Paint(Paint.ANTI_ALIAS_FLAG);
//		path.addCircle(50, 200, 50, Direction.CCW);
		
		//Factory(工程)
		hmbb=BitmapFactory.decodeFile("ssde");
	} 

	@Override
	protected void onDraw(Canvas canvas) {
		// TODO 自动生成的方法存根
		super.onDraw(canvas);
//		paint.setTextSize(50);
//		canvas.drawText("Hello World", 50,30, paint);
//		canvas.drawTextOnPath("Hello World", path,0 , 0, paint);
		
		canvas.drawBitmap(hmbb,50 ,100 ,null);
	}



}
