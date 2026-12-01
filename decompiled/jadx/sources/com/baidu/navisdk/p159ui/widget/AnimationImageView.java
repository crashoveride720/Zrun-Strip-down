package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes3.dex */
public class AnimationImageView extends ImageView {

    public interface OnFrameAnimationListener {
        void onEnd();

        void onStart();
    }

    public AnimationImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public void loadAnimation(int i10, final OnFrameAnimationListener onFrameAnimationListener) {
        setImageResource(i10);
        AnimationDrawable animationDrawable = (AnimationDrawable) getDrawable();
        animationDrawable.start();
        if (onFrameAnimationListener != null) {
            onFrameAnimationListener.onStart();
        }
        int duration = 0;
        for (int i11 = 0; i11 < animationDrawable.getNumberOfFrames(); i11++) {
            duration += animationDrawable.getDuration(i11);
        }
        new Handler().postDelayed(new Runnable() { // from class: com.baidu.navisdk.ui.widget.AnimationImageView.1
            @Override // java.lang.Runnable
            public void run() {
                OnFrameAnimationListener onFrameAnimationListener2 = onFrameAnimationListener;
                if (onFrameAnimationListener2 != null) {
                    onFrameAnimationListener2.onEnd();
                }
            }
        }, duration);
    }

    public AnimationImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AnimationImageView(Context context) {
        super(context);
    }

    public void loadAnimation(int i10) {
        setImageResource(i10);
        ((AnimationDrawable) getDrawable()).start();
    }
}
