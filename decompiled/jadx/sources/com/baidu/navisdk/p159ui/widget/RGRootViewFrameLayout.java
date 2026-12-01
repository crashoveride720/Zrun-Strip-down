package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class RGRootViewFrameLayout extends FrameLayout {
    private WeakReference<ViewTreeObserver.OnGlobalLayoutListener> mListener;

    public RGRootViewFrameLayout(Context context) {
        super(context);
    }

    public void addOnGlobalLayoutListener(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        this.mListener = new WeakReference<>(onGlobalLayoutListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        WeakReference<ViewTreeObserver.OnGlobalLayoutListener> weakReference;
        super.onAttachedToWindow();
        if (!getViewTreeObserver().isAlive() || (weakReference = this.mListener) == null || weakReference.get() == null) {
            return;
        }
        getViewTreeObserver().addOnGlobalLayoutListener(this.mListener.get());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        WeakReference<ViewTreeObserver.OnGlobalLayoutListener> weakReference;
        super.onDetachedFromWindow();
        if (!getViewTreeObserver().isAlive() || (weakReference = this.mListener) == null || weakReference.get() == null) {
            return;
        }
        getViewTreeObserver().removeGlobalOnLayoutListener(this.mListener.get());
    }

    public RGRootViewFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public RGRootViewFrameLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
