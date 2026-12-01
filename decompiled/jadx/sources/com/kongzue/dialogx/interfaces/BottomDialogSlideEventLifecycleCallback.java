package com.kongzue.dialogx.interfaces;

import android.view.MotionEvent;
import android.view.View;
import com.kongzue.dialogx.interfaces.BaseDialog;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BottomDialogSlideEventLifecycleCallback<D extends BaseDialog> extends DialogLifecycleCallback<D> {
    public boolean onSlideClose(D d10) {
        return false;
    }

    public boolean onSlideTouchEvent(D d10, View view, MotionEvent motionEvent) {
        return false;
    }
}
