package com.example.bulls;

import java.util.Random;

import android.app.Activity;
import android.os.Bundle;
import android.text.InputType;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class SecondActivity extends Activity implements OnClickListener{
	private String answer;// 随机数
	private Button button,button6,button8;
	private EditText editText;
	private Boolean not4Digit,repetition,haveNonDigit,capZero;
	private TextView[] textView=new TextView[6];
	private int count,AA,BB;
	private boolean yes;
	private TextView textView4;
	
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.secondactivity_main);
		answer=generateNum();
		getObjects();
		button.setOnClickListener(this);
		button6.setOnClickListener(this);
		button8.setOnClickListener(this);

	}
	//按钮
	private void getObjects() {
		button=(Button) findViewById(R.id.btn);
		editText=(EditText) findViewById(R.id.edit);
		textView[0]=(TextView) findViewById(R.id.st1);
		textView[1]=(TextView) findViewById(R.id.st2);
		textView[2]=(TextView) findViewById(R.id.st3);
		textView[3]=(TextView) findViewById(R.id.st4);
		textView[4]=(TextView) findViewById(R.id.st5);
		textView4=(TextView) findViewById(R.id.st6);
		button6=(Button) findViewById(R.id.btn1);
		button8=(Button) findViewById(R.id.btn2);
	}
	private String generateNum() {
		int[] ranNum = new int[4];
		Random rdmRandom = new Random();
		ranNum[0] = rdmRandom.nextInt(9) + 1;// 千位数不能为零
		// 产生百位数
		do {
			ranNum[1] = rdmRandom.nextInt(10);
		} while (ranNum[0] == ranNum[1]);
		//十位数
		do{
			ranNum[2] = rdmRandom.nextInt(10);
		}
		while(ranNum[2]==ranNum[1]||ranNum[2]==ranNum[0]);
		do{
			ranNum[3]=rdmRandom.nextInt(10);

		}
		while(ranNum[3]==ranNum[2]||ranNum[3]==ranNum[1]||ranNum[3]==ranNum[0]);
		String string=String.valueOf(ranNum[0]*1000+ranNum[1]*100+ranNum[2]*10+ranNum[3]);
		Log.v("random", string);
		return string;
	}

	@Override
	public void onClick(View arg0) {
		// TODO 自动生成的方法存根
		switch (arg0.getId()) {
		case R.id.btn://确定按钮
			enterAction();
			break;
		case R.id.btn1:
			reset();

		default:
			break;
		}
	}
	private void reset() {
		// TODO 自动生成的方法存根
		count=0;
		for(int i=0;i<5;i++)
			textView[i].setText("");
		textView4.setText("");
		editText.setInputType(InputType.TYPE_MASK_CLASS);//启用手机软键盘
		button.setClickable(true);//单击事件失效
		editText.setText("");
	}
	private void enterAction() {
		// TODO 自动生成的方法存根
		yes=false;
		String string=editText.getText().toString();
		not4Digit=repetition=haveNonDigit=capZero=false;
		if(string.length()!=4)
		{
			not4Digit=true;

		}
		else {
			for(int i=0;i<4;i++)
			{
				for(int j=i+1;j<4;j++)
				{
					if(string.charAt(i)==string.charAt(j))
					{
						repetition=true;
						break;
					}
				}
			}
			for(int i=0;i<4;i++)
				if(string.charAt(i)<'0'||string.charAt(i)>'9')
					haveNonDigit=true;
			if(string.charAt(0)=='0')
				capZero=true;
		}
		if(not4Digit)
		{
			Toast.makeText(this, "请输入四位数字", Toast.LENGTH_LONG).show();

		}
		else if (repetition) {
			Toast.makeText(this, "四位数字不能相等", Toast.LENGTH_LONG).show();

		}
		else {
			if(haveNonDigit)
			{
				Toast.makeText(this, "不规则", Toast.LENGTH_LONG).show();

			}
			else if(capZero)
			{
				Toast.makeText(this, "首字母不能为0", Toast.LENGTH_LONG).show();

			}


		}
		editText.setText("");
		if(!not4Digit&&!repetition&&!haveNonDigit&&!capZero)
		{
			count++;
			AA=BB=0;
			for(int i=0;i<4;i++)
				for(int j=0;j<4;j++)
				{
					if(string.charAt(i)==answer.charAt(j))
						if(i==j)
							AA++;
						else
							BB++;
					
				}
			textView[count-1].setText(string+" "+AA+'A'+BB+'B');
		}
		if(string.equals(answer))
		{
			yes=true;
			if(count<=2)
			{
				Toast.makeText(this, "天才", Toast.LENGTH_LONG).show();
			}
			else {
				Toast.makeText(this, "猜对", Toast.LENGTH_LONG).show();
			}
		}
		if(count==5||yes)
		{
			textView4.setText("正确答案:"+" "+answer);
			editText.setInputType(InputType.TYPE_NULL);//禁用手机软键盘
			button.setClickable(false);//单击事件失效
		
		}
	}
}
