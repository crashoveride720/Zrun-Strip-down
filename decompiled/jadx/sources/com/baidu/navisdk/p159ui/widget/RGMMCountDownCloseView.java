package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class RGMMCountDownCloseView extends LinearLayout {
    private final TextView countDownText;
    private final View mLayout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGMMCountDownCloseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        setBackgroundResource(C4662R.drawable.nsdk_ugc_count_down_close_view_bg);
        setGravity(17);
        int dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_7dp);
        setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
        View viewM37782a = C7080b.m37782a(context, C4662R.layout.nsdk_layout_count_down_close_view, this);
        viewM37782a.getClass();
        this.mLayout = viewM37782a;
        View viewFindViewById = viewM37782a.findViewById(C4662R.id.count_down_time_text);
        viewFindViewById.getClass();
        this.countDownText = (TextView) viewFindViewById;
    }

    public final void setClickListener(View.OnClickListener onClickListener) {
        onClickListener.getClass();
        this.mLayout.setOnClickListener(onClickListener);
    }

    public final void setNoCountDown() {
        this.countDownText.setVisibility(8);
    }

    public final void updateCountDownTime(int i10) {
        TextView textView = this.countDownText;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        sb2.append('s');
        textView.setText(sb2.toString());
    }
}
