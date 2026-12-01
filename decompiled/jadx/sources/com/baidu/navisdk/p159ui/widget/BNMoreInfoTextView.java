package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;

/* JADX INFO: loaded from: classes3.dex */
public final class BNMoreInfoTextView extends LinearLayout {
    private final View mLayout;
    private final View mShadowView;
    private final TextView mTextView;

    public BNMoreInfoTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View viewInflate = LayoutInflater.from(context).inflate(C4662R.layout.nsdk_more_info_layout, this);
        viewInflate.getClass();
        this.mLayout = viewInflate;
        View viewFindViewById = viewInflate.findViewById(C4662R.id.more_info_text);
        viewFindViewById.getClass();
        this.mTextView = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(C4662R.id.more_info_shadow);
        viewFindViewById2.getClass();
        this.mShadowView = viewFindViewById2;
    }

    public final View getMLayout() {
        return this.mLayout;
    }

    public final View getMShadowView() {
        return this.mShadowView;
    }

    public final TextView getMTextView() {
        return this.mTextView;
    }

    public final void setClickListener(View.OnClickListener onClickListener) {
        onClickListener.getClass();
        this.mLayout.setOnClickListener(onClickListener);
    }

    public final void setShadow(Drawable drawable) {
        drawable.getClass();
        this.mShadowView.setBackground(drawable);
    }

    public final void setText(String str) {
        str.getClass();
        this.mTextView.setText(str);
    }

    public final void setTextBackground(String str) {
        str.getClass();
        this.mTextView.setBackgroundColor(Color.parseColor(str));
    }

    public final void setTextColor(String str) {
        str.getClass();
        this.mTextView.setTextColor(Color.parseColor(str));
    }

    public final void setTextSize(int i10) {
        this.mTextView.setTextSize(i10);
    }
}
