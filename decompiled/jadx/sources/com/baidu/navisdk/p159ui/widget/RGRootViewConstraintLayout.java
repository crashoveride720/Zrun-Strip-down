package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class RGRootViewConstraintLayout extends ConstraintLayout {
    private WeakReference<ViewTreeObserver.OnGlobalLayoutListener> mListener;

    public RGRootViewConstraintLayout(Context context) {
        super(context);
    }

    public final void addOnGlobalLayoutListener(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        this.mListener = new WeakReference<>(onGlobalLayoutListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        WeakReference<ViewTreeObserver.OnGlobalLayoutListener> weakReference;
        super.onAttachedToWindow();
        if (!getViewTreeObserver().isAlive() || (weakReference = this.mListener) == null || weakReference.get() == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        WeakReference<ViewTreeObserver.OnGlobalLayoutListener> weakReference2 = this.mListener;
        weakReference2.getClass();
        viewTreeObserver.addOnGlobalLayoutListener(weakReference2.get());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        WeakReference<ViewTreeObserver.OnGlobalLayoutListener> weakReference;
        super.onDetachedFromWindow();
        if (!getViewTreeObserver().isAlive() || (weakReference = this.mListener) == null || weakReference.get() == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        WeakReference<ViewTreeObserver.OnGlobalLayoutListener> weakReference2 = this.mListener;
        weakReference2.getClass();
        viewTreeObserver.removeGlobalOnLayoutListener(weakReference2.get());
    }

    public RGRootViewConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public RGRootViewConstraintLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
