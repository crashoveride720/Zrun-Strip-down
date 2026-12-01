package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes3.dex */
public class BNMockRelativeLayout extends RelativeLayout {
    private VisibleChangeListener mVisibleChangeListener;

    public interface VisibleChangeListener {
        void onChanged(int i10);
    }

    public BNMockRelativeLayout(Context context) {
        super(context);
        this.mVisibleChangeListener = null;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        VisibleChangeListener visibleChangeListener = this.mVisibleChangeListener;
        if (visibleChangeListener == null || view != this) {
            return;
        }
        visibleChangeListener.onChanged(i10);
    }

    public void setOnVisibleChangeListener(VisibleChangeListener visibleChangeListener) {
        this.mVisibleChangeListener = visibleChangeListener;
    }

    public BNMockRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mVisibleChangeListener = null;
    }

    public BNMockRelativeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mVisibleChangeListener = null;
    }
}
