package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.SeekBar;

/* JADX INFO: loaded from: classes3.dex */
public class BNNoClickSeekBar extends SeekBar {
    public BNNoClickSeekBar(Context context) {
        super(context);
    }

    private boolean isTouchInThumb(MotionEvent motionEvent, Rect rect) {
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        int thumbOffset = (rect.left - getThumbOffset()) + getPaddingLeft();
        return x10 >= ((float) thumbOffset) && x10 <= ((float) (rect.width() + thumbOffset)) && y10 >= ((float) rect.top) && y10 <= ((float) rect.bottom);
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || isTouchInThumb(motionEvent, getThumb().getBounds())) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public BNNoClickSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BNNoClickSeekBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
