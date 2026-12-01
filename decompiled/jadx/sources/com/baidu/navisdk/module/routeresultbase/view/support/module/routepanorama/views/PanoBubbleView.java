package com.baidu.navisdk.module.routeresultbase.view.support.module.routepanorama.views;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: loaded from: classes2.dex */
public final class PanoBubbleView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private TextView f26000a;

    /* JADX INFO: renamed from: b */
    private View f26001b;

    public PanoBubbleView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m25405a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m25405a(Context context) {
        setBackgroundResource(C4662R.drawable.nsdk_rr_oval_big_bubble);
        setOrientation(0);
        setGravity(16);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_20dp);
        setPadding(dimensionPixelSize, getPaddingTop(), dimensionPixelSize, getPaddingBottom());
        LayoutInflater.from(context).inflate(C4662R.layout.nsdk_layout_route_panorama_bubble_view, (ViewGroup) this, true);
        this.f26000a = (TextView) findViewById(C4662R.id.route_pano_desc_txt);
        this.f26001b = findViewById(C4662R.id.route_pano_show_full_img_txt);
    }

    public Bundle getRightContentSizeBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt("l", this.f26001b.getLeft());
        bundle.putInt("r", getMeasuredWidth());
        bundle.putInt(C11807bt.f67031aO, getMeasuredHeight());
        bundle.putInt("b", 0);
        return bundle;
    }

    public void setDesc(String str) {
        TextView textView = this.f26000a;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public PanoBubbleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
