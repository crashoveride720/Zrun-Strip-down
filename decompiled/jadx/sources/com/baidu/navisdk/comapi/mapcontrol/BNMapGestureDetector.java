package com.baidu.navisdk.comapi.mapcontrol;

import android.os.Handler;
import android.os.Looper;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
public class BNMapGestureDetector extends GestureDetector {
    private boolean hasLongPressEvent;
    private boolean hasTriggerDoubleTapEvent;
    private GestureDetector.OnGestureListener mListener;

    public BNMapGestureDetector(GestureDetector.OnGestureListener onGestureListener) {
        super(onGestureListener, new Handler(Looper.getMainLooper()));
        this.hasTriggerDoubleTapEvent = false;
        this.hasLongPressEvent = false;
        this.mListener = onGestureListener;
    }

    @Override // android.view.GestureDetector
    public boolean onTouchEvent(MotionEvent motionEvent) {
        LogUtil.m37974e("BNMapGestureDetector", "onTouchEvent()");
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        StringBuilder sb2 = new StringBuilder();
        int i10 = action & 255;
        sb2.append(i10);
        sb2.append("");
        sb2.append(this.hasTriggerDoubleTapEvent);
        sb2.append(this.hasLongPressEvent);
        sb2.append(this.mListener instanceof GestureDetector.OnDoubleTapListener);
        LogUtil.m37974e("BNMapGestureDetector", sb2.toString());
        if (i10 == 2) {
            if (this.hasTriggerDoubleTapEvent && this.hasLongPressEvent) {
                LogUtil.m37974e("BNMapGestureDetector", "onDoubleTapEvent()");
                GestureDetector.OnGestureListener onGestureListener = this.mListener;
                if (onGestureListener != null && (onGestureListener instanceof GestureDetector.OnDoubleTapListener)) {
                    return ((GestureDetector.OnDoubleTapListener) onGestureListener).onDoubleTapEvent(motionEvent);
                }
            }
        } else if (i10 == 1) {
            this.hasTriggerDoubleTapEvent = false;
            this.hasLongPressEvent = false;
        }
        return zOnTouchEvent;
    }

    public void setHasLongPressEvent(boolean z10) {
        this.hasLongPressEvent = z10;
    }

    public void setHasTriggerDoubleTapEvent(boolean z10) {
        this.hasTriggerDoubleTapEvent = z10;
    }
}
