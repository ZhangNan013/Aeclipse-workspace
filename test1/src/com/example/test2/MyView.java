package com.example.test2;

import android.R.integer;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

public class MyView extends View {

	private int recorder;
	private boolean flag;
	private int x;
	public MyView(Context context) {
		super(context);
		// TODO 自动生成的构造函数存根
		recorder=0;
		flag=true;
	}

	@Override
	protected void onDraw(Canvas canvas) {
		// TODO 自动生成的方法存根
		super.onDraw(canvas);
		recorder++;
		if(flag)
		{
			canvas.drawARGB(255, 0, 255, 0);
			if(recorder%5==0){
				
				flag=false;
			}
		}
		
		else {
			 
				canvas.drawARGB(255, 255, 0, 0);
				if(recorder%5==0){
					flag=true;
				}
			
		}	
		
		
		//重绘方法
		invalidate();
		//postInvalidate();
		
		
		
	}
	
}
