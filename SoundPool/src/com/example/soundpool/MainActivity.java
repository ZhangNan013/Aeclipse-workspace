package com.example.soundpool;

import android.R.integer;
import android.media.AudioManager;
import android.media.SoundPool;
import android.os.Bundle;
import android.app.Activity;
import android.view.KeyEvent;
import android.view.Menu;

public class MainActivity extends Activity {

	private SoundPool soundPool;
	private int[]soundIds;
	private int[]ids={R.raw.ding,R.raw.ding, R.raw.ringout};
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_main);
		soundPool=new SoundPool(3, AudioManager.STREAM_MUSIC, 0);
		soundIds=new int[3];
		for (int i = 0; i < ids.length; i++) {
			soundIds[i]=soundPool.load(this, ids[i],1);
		}


	}


	@Override
	public boolean onKeyDown(int keyCode, KeyEvent event) {
		// TODO 自动生成的方法存根
		super.onKeyDown(keyCode, event);
		switch (keyCode) {
		case KeyEvent.KEYCODE_DPAD_LEFT:
			soundPool.play(soundIds[0], 1, 1, 1, 0, 1);
			break;
		case KeyEvent.KEYCODE_DPAD_RIGHT:
			soundPool.play(soundIds[1], 1, 1, 1, 0, 1);
			break;
	
		case KeyEvent.KEYCODE_DPAD_UP:
			soundPool.play(soundIds[2], 1, 1, 1, 0, 1);
			break;
	
		case KeyEvent.KEYCODE_DPAD_DOWN:

			break;

		default:
			break;
		}
		return true;
		
	}
protected void onDestroy()
{
	super.onDestroy();
	soundPool.release();
}
}
