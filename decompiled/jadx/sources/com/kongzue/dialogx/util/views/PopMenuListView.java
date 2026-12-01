package com.kongzue.dialogx.util.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.ListView;

/* JADX INFO: loaded from: classes2.dex */
public class PopMenuListView extends ListView {
    private float maxHeight;

    public PopMenuListView(Context context) {
        super(context);
        this.maxHeight = -1.0f;
    }

    public float getMaxHeight() {
        return this.maxHeight;
    }

    public boolean isCanScroll() {
        return (getFirstVisiblePosition() == 0 && getCount() == getLastVisiblePosition() + 1) ? false : true;
    }

    @Override // android.widget.ListView, android.widget.AbsListView
    public void layoutChildren() {
        try {
            super.layoutChildren();
        } catch (IllegalStateException unused) {
            ((BaseAdapter) getAdapter()).notifyDataSetChanged();
            super.layoutChildren();
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i10, int i11) {
        int size = View.MeasureSpec.getSize(i11);
        float f10 = this.maxHeight;
        if (f10 <= size && f10 > -1.0f) {
            i11 = View.MeasureSpec.makeMeasureSpec(Float.valueOf(f10).intValue(), Integer.MIN_VALUE);
        }
        super.onMeasure(i10, i11);
    }

    public PopMenuListView setMaxHeight(float f10) {
        this.maxHeight = f10;
        return this;
    }

    public PopMenuListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.maxHeight = -1.0f;
    }

    public PopMenuListView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.maxHeight = -1.0f;
    }
}
