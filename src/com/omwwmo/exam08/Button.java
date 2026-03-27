package com.omwwmo.exam08;

public class Button {
	OnClickListener onClickListener;
	
	public void setOnClickListener(OnClickListener onClickListener) {
		this.onClickListener = onClickListener;
	}

	public void touch() {
		onClickListener.onClick();
	}
	
	interface OnClickListener {
		void onClick();
	}
}
