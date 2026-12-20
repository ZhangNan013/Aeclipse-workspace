package com.example.work;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class FourthActivity extends Activity {
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.fourthactivity_main);



	}
	
	public void onClick(View view)
	{
		Intent intent=new Intent(this,FifthActivity.class);
		startActivity(intent);
		finish();

	}
}
