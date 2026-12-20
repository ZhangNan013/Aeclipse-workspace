package com.example.work;

import java.security.PublicKey;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.sax.EndElementListener;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class ThirdActivity extends Activity {
	private EditText editText;
	private Button button;
	private TextView textView;
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.thirdactivity_main);
		editText=(EditText) findViewById(R.id.et);
		button=(Button) findViewById(R.id.bt);
		textView=(TextView) findViewById(R.id.text);
		//¼´Ê±ÏûÏ¢¿ò
		

	}
	public void onClick(View view)
	{

	String	string=editText.getText().toString();
	textView.setText(string);
	textView.setBackgroundColor(Color.rgb(0, 187,0));
	textView.setTextColor(Color.WHITE);
	if(editText.length()==0)
	{
		Toast toast=Toast.makeText(this, R.string.sends,1);
		toast.show();
	}
	else{
		Toast toast=Toast.makeText(this, R.string.fail,1);
		toast.show();
	}
	
	editText.setText("");
	
	}
}
