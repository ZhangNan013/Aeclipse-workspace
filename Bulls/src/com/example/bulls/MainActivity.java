package com.example.bulls;

import com.example.bulls.R.id;

import android.R.integer;
import android.os.Bundle;
import android.app.Activity;
import android.content.Intent;
import android.view.Menu;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;

public class MainActivity extends Activity implements OnClickListener {

	private Button[]buttons;
	private int[] ids={R.id.start,R.id.continues,R.id.about,R.id.exit};
	private Button button1;
	private Button button2;
	private Button button3;
	private Button button4;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        buttons=new Button[4];
       
        for(int i=0;i<4;i++)
        {
        	buttons[i]=(Button) findViewById(ids[i]);
        	 //注册监听器
        	  buttons[i].setOnClickListener(this);
        	//设置标签
        	  buttons[i].setTag(i+1);
        }

        
       
    }


 


	@Override
	public void onClick(View arg0) {
		// TODO 自动生成的方法存根
		int ta=(Integer) arg0.getTag();
		switch (ta) {
		case 1: case 2:
			//切换activity
			Intent intent=new Intent(this,SecondActivity.class);
			startActivity(intent);
			
			break;

		default:
			break;
		}
	}
    
}
