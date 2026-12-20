package com.example.drawabletest;

import android.R.color;
import android.R.integer;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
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
	private Bitmap bitmap;
	public MyView(Context context) {
		super(context);	
		Resources res=getResources();
		bitmap=BitmapFactory.decodeResource(res, R.drawable.bitmap);
		paint = new Paint(Paint.ANTI_ALIAS_FLAG);
			}        
	@Override
	protected void onDraw(Canvas canvas) {
		// TODO 自动生成的方法存根
		super.onDraw(canvas);
		canvas.drawBitmap(bitmap, this.getWidth()/2-bitmap.getWidth()/2,
				this.getHeight()/2-bitmap.getHeight()/2, null);
		canvas.drawText("图片W:"+bitmap.getWidth()+",H:"+bitmap.getHeight(), 
				this.getWidth()/2-bitmap.getWidth()/2, 
				this.getHeight()/2+bitmap.getHeight()/2+30, 
				paint);
	}



}
