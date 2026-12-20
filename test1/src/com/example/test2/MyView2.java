package com.example.test2;

import android.R.integer;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;

public class MyView2 extends View {
	private int flag;
	private int x;//1r,2g,3b,4o 颜色
	public MyView2(Context context, AttributeSet attrs) {
		super(context, attrs);
		// TODO 自动生成的构造函数存根
		x=1;
		flag=1;
	}

	@Override
	protected void onDraw(Canvas canvas) {
		// TODO 自动生成的方法存根
		super.onDraw(canvas);
		
		switch (x) {
		case 1:
			canvas.drawColor(Color.BLACK);
			if(flag%5==0)
				x=2;
			break;
		case 2:
			canvas.drawColor(Color.GRAY);
			if(flag%5==0)
				x=3;
			break;
		case 3:
			canvas.drawColor(Color.GREEN);
			if(flag%5==0)
				x=4;
			break;
		case 4:
			canvas.drawColor(Color.RED);
			if(flag%5==0)
				x=1;
			break;
		}
		flag++;
		
		//重绘方法
		invalidate();
		//postInvalidate();
		
		
		
	}
	
}
