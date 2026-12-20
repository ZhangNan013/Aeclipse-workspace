package com.example.work;

import java.util.ArrayList;

import android.R.string;
import android.os.Bundle;
import android.app.Activity;
import android.content.Intent;
import android.view.Menu;
import android.view.View;
import android.widget.AdapterView;
import android.widget.TextView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.ListView;

public class SecondActivity extends Activity implements OnItemClickListener {
	private ListView listView;
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.secondactivity_main);
		listView = (ListView) findViewById(R.id.menu);
		listView.setOnItemClickListener(this);
	}

	@Override
	public void onItemClick(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
		// TODO 自动生成的方法存根
		Intent intent = new Intent(this,ThirdActivity.class);
		Intent intent2 = new Intent(this,FourthActivity.class);

		switch (arg2) {
		case 1:
			startActivity(intent);
			break;

		default:
			startActivity(intent2);
			break;
		}
	}
}
