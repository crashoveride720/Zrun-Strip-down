package com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.city.C5292a;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.C5307e;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.navimageloader.C7376b;
import com.baidu.navisdk.util.navimageloader.C7377c;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: loaded from: classes2.dex */
public class CarPassWeatherView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private Context f25930a;

    /* JADX INFO: renamed from: b */
    private LinearLayout f25931b;

    /* JADX INFO: renamed from: c */
    private ImageView f25932c;

    /* JADX INFO: renamed from: d */
    private TextView f25933d;

    /* JADX INFO: renamed from: e */
    private TextView f25934e;

    /* JADX INFO: renamed from: f */
    private FrameLayout f25935f;

    /* JADX INFO: renamed from: g */
    private ImageView f25936g;

    public CarPassWeatherView(Context context) {
        super(context);
        this.f25930a = context;
        m25300a();
    }

    /* JADX INFO: renamed from: b */
    private int m25302b(boolean z10) {
        FrameLayout frameLayout;
        LinearLayout linearLayout;
        if (z10 && (linearLayout = this.f25931b) != null) {
            return linearLayout.getMeasuredHeight();
        }
        if (z10 || (frameLayout = this.f25935f) == null) {
            return 0;
        }
        return frameLayout.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: c */
    private int m25303c(boolean z10) {
        FrameLayout frameLayout;
        LinearLayout linearLayout;
        if (z10 && (linearLayout = this.f25931b) != null) {
            return linearLayout.getMeasuredWidth();
        }
        if (z10 || (frameLayout = this.f25935f) == null) {
            return 0;
        }
        return frameLayout.getMeasuredWidth();
    }

    /* JADX INFO: renamed from: a */
    public void m25305a(C5292a c5292a, boolean z10, int i10) {
        if (c5292a == null || !C5307e.m25294a(c5292a.f25811g)) {
            return;
        }
        LinearLayout linearLayout = this.f25931b;
        if (!z10) {
            linearLayout.setVisibility(8);
            this.f25935f.setVisibility(0);
            int i11 = i10 % 2;
            FrameLayout frameLayout = this.f25935f;
            if (i11 != 0) {
                frameLayout.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_rr_pass_weather_small_right_bubble));
            } else {
                frameLayout.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_rr_pass_weather_small_left_bubble));
            }
            m25301a(this.f25936g, c5292a.f25813i, C5307e.m25287a(c5292a.f25811g, true));
            return;
        }
        linearLayout.setVisibility(0);
        this.f25935f.setVisibility(8);
        m25301a(this.f25932c, c5292a.f25813i, C5307e.m25287a(c5292a.f25811g, true));
        this.f25933d.setText(c5292a.f25805a);
        this.f25934e.setText("途经时" + c5292a.f25811g + " " + c5292a.f25812h);
    }

    public CarPassWeatherView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25930a = context;
        m25300a();
    }

    public CarPassWeatherView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f25930a = context;
        m25300a();
    }

    /* JADX INFO: renamed from: a */
    private void m25300a() {
        LayoutInflater layoutInflater = (LayoutInflater) this.f25930a.getSystemService("layout_inflater");
        if (layoutInflater != null) {
            layoutInflater.inflate(C4662R.layout.nsdk_layout_rr_navi_pass_weather_info, this);
        }
        this.f25931b = (LinearLayout) findViewById(C4662R.id.big_weather_container);
        this.f25932c = (ImageView) findViewById(C4662R.id.big_weather_icon);
        this.f25933d = (TextView) findViewById(C4662R.id.city_name);
        this.f25934e = (TextView) findViewById(C4662R.id.weather_describe);
        this.f25935f = (FrameLayout) findViewById(C4662R.id.small_weather_container);
        this.f25936g = (ImageView) findViewById(C4662R.id.small_weather_icon);
    }

    /* JADX INFO: renamed from: a */
    public Bundle m25304a(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putInt("l", 0);
        bundle.putInt("r", m25303c(z10));
        bundle.putInt(C11807bt.f67031aO, 0);
        bundle.putInt("b", m25302b(z10));
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    private void m25301a(ImageView imageView, String str, int i10) {
        C7377c.m38836d().m38840a(str, imageView, new C7376b.b().m38830a(i10).m38832b(i10).m38831a());
    }
}
