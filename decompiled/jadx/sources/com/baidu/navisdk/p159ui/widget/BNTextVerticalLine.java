package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.baidu.navisdk.embed.C4662R;

/* JADX INFO: loaded from: classes3.dex */
public class BNTextVerticalLine extends LinearLayout {
    private final View mView;

    public BNTextVerticalLine(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(C4662R.layout.nsdk_layout_vertical_line, (ViewGroup) this, true);
        this.mView = findViewById(C4662R.id.text_vertical_line);
    }

    public void setViewAlpha(float f10) {
        View view = this.mView;
        if (view != null) {
            view.setAlpha(f10);
        }
    }

    public void updateViewBackground(int i10) {
        View view = this.mView;
        if (view != null) {
            view.setBackgroundColor(i10);
        }
    }

    public BNTextVerticalLine(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public BNTextVerticalLine(Context context) {
        this(context, null);
    }
}
