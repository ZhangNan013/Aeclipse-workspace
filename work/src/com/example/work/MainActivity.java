package com.example.work;

import android.R.integer;
import android.os.Bundle;
import android.app.Activity;
import android.content.Intent;
import android.text.InputType;
import android.view.Menu;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;


public class MainActivity extends Activity {
	private EditText zhEditText;
	private EditText mmEdiText;
	private Button button;
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_main);
		button=(Button) findViewById(R.id.en);
		zhEditText=(EditText) findViewById(R.id.zh);
		mmEdiText=(EditText) findViewById(R.id.mm);
	}

	public void onClick(View view)
	{
		String zh=zhEditText.getText().toString();
		String mm=mmEdiText.getText().toString();
		//if(zh.length()>5&&mm.length()>4){
		//切换界面
		Intent intent=new Intent(this,SecondActivity.class);
		startActivity(intent);
		//销毁当前Activity
		finish();
		//}

	}
}
