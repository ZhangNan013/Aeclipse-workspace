package com.example.GameA;

import java.util.Random;

import com.example.GameA.R;
import android.graphics.Color;
import android.os.Bundle;
import android.app.Activity;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends Activity implements android.view.View.OnClickListener {
	private ImageView image;
	private ImageView image2;
	private ImageView image3;
	private Button button;
	private boolean open;// 判断卡牌执行一次
	private TextView score1;// 得分文本
	private TextView score2;// 得分文本
	private TextView title;// 标题
	int sum;// 得分计时器
	int wrong;// 得分计时器

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_main);
		image = (ImageView) findViewById(R.id.iv1);
		image2 = (ImageView) findViewById(R.id.iv2);
		image3 = (ImageView) findViewById(R.id.iv3);
		button = (Button) findViewById(R.id.button);
		score1 = (TextView) findViewById(R.id.scoretrue);
		score2 = (TextView) findViewById(R.id.scorefalse);
		title = (TextView) findViewById(R.id.tv);
		button.setEnabled(false);// button开关
		image.setOnClickListener(this);
		image2.setOnClickListener(this);
		image3.setOnClickListener(this);
		open = true;// image判断开关
		sum = 0;
		wrong = 0;

	}

	// button单击按钮
	public void onbutton(View view) {
		// 恢复背景图片
		image.setImageResource(R.drawable.bg);
		image2.setImageResource(R.drawable.bg);
		image3.setImageResource(R.drawable.bg);
		// 恢复透明度
		image.setAlpha(1000);
		image2.setAlpha(1000);
		image3.setAlpha(1000);
		open = true;// 开启
		button.setEnabled(false);
		title.setText(R.string.title);
		title.setTextColor(Color.BLACK);
	}

	// 卡牌方法
	public void onClick(View arg0) {
		// TODO 自动生成的方法存根
		// 牌的透明度
		if (open == true) {
			// 用来寻找黑桃a的位置
			int tag;
			image.setTag(1);
			image2.setTag(2);
			image3.setTag(3);
			tag = (Integer) arg0.getTag();
			if (tag == 1) {
				title.setText(R.string.title1);
				title.setTextColor(Color.RED);
				sum++;
				score1.setText("" + sum);
			} else {
				title.setText(R.string.title2);
				title.setTextColor(Color.BLUE);
				wrong++;
				score2.setText("" + wrong);
			}
			// 透明度
			image.setAlpha(70);
			image2.setAlpha(70);
			image3.setAlpha(70);
			// 卡牌顺序
			image.setImageResource(R.drawable.first);
			image2.setImageResource(R.drawable.second);
			image3.setImageResource(R.drawable.third);
			Random random = new Random();
			int i = random.nextInt(6) + 1;
			ImageView view;
			// 排列方式
			switch (i) {
			case 1:
				// 123
				break;
			case 2:
				image = image;
				view = image2;
				image2 = image3;
				image3 = view;// 132
				break;
			case 3:
				view = image;
				image = image2;
				image2 = view;
				image3 = image3;// 213
				break;
			case 4:
				view = image;
				image = image2;
				image2 = image3;
				image3 = view;// 231
				break;
			case 5:
				view = image;
				image = image3;
				image2 = image2;
				image3 = view;
				// 312
				break;

			case 6:
				view = image;
				image = image3;
				image3 = view;
				view = image2;
				image2 = image3;
				image3 = view;
				// 312
				break;
			default:
				break;
			}

			// 被单击ImageView的透明度
			image.setId(001);
			image2.setId(002);
			image3.setId(003);
			int ids;
			ids = (Integer) arg0.getId();
			if (ids == 1) {
				image.setAlpha(1000);
			}
			if (ids == 2) {
				image2.setAlpha(1000);
			}
			if (ids == 3) {
				image3.setAlpha(1000);
			}
			button.setEnabled(true);
			open = false;
		}
	}
}
