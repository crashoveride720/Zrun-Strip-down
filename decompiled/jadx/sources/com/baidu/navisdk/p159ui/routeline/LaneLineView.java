package com.baidu.navisdk.p159ui.routeline;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.baidu.navisdk.embed.C4662R;

/* JADX INFO: loaded from: classes3.dex */
public class LaneLineView extends LinearLayout {
    public LaneLineView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m37751a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m37751a(Context context) {
        setBackground(getResources().getDrawable(C4662R.drawable.bnav_rg_bg_lane_line));
    }

    private ColorDrawable getErrorColorDrawable() {
        return new ColorDrawable(5149694);
    }

    public LaneLineView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m37751a(context);
    }
}
