package com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.C4907m;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: loaded from: classes2.dex */
public class MeteorBubbleView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private Context f25888a;

    /* JADX INFO: renamed from: b */
    private LinearLayout f25889b;

    /* JADX INFO: renamed from: c */
    private ImageView f25890c;

    /* JADX INFO: renamed from: d */
    private TextView f25891d;

    /* JADX INFO: renamed from: e */
    private TextView f25892e;

    /* JADX INFO: renamed from: f */
    private TextView f25893f;

    /* JADX INFO: renamed from: g */
    private TextView f25894g;

    /* JADX INFO: renamed from: h */
    private LinearLayout f25895h;

    /* JADX INFO: renamed from: i */
    private FrameLayout f25896i;

    /* JADX INFO: renamed from: j */
    private ImageView f25897j;

    /* JADX INFO: renamed from: k */
    private boolean f25898k;

    public MeteorBubbleView(Context context, boolean z10) {
        super(context);
        this.f25888a = context;
        this.f25898k = z10;
        m25259a();
    }

    /* JADX INFO: renamed from: b */
    private int m25260b(boolean z10) {
        FrameLayout frameLayout;
        LinearLayout linearLayout;
        if (z10 && (linearLayout = this.f25889b) != null) {
            return linearLayout.getMeasuredHeight();
        }
        if (z10 || (frameLayout = this.f25896i) == null) {
            return 0;
        }
        return frameLayout.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: c */
    private int m25261c(boolean z10) {
        FrameLayout frameLayout;
        LinearLayout linearLayout;
        if (z10 && (linearLayout = this.f25889b) != null) {
            return linearLayout.getMeasuredWidth();
        }
        if (z10 || (frameLayout = this.f25896i) == null) {
            return 0;
        }
        return frameLayout.getMeasuredWidth();
    }

    /* JADX INFO: renamed from: a */
    public void m25263a(C4907m c4907m, boolean z10, int i10, boolean z11) {
        if (C5307e.m25298b(c4907m)) {
            LinearLayout linearLayout = this.f25889b;
            if (!z10) {
                linearLayout.setVisibility(8);
                this.f25896i.setVisibility(0);
                int i11 = i10 % 2;
                FrameLayout frameLayout = this.f25896i;
                if (i11 == 0) {
                    frameLayout.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_rr_pass_weather_small_right_bubble));
                } else {
                    frameLayout.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_rr_pass_weather_small_left_bubble));
                }
                C5307e.m25289a(this.f25897j, c4907m, z11);
                return;
            }
            linearLayout.setVisibility(0);
            this.f25896i.setVisibility(8);
            C5307e.m25289a(this.f25890c, c4907m, z11);
            boolean z12 = c4907m.f23376a == 0 || TextUtils.isEmpty(c4907m.f23380e.f23394b) || TextUtils.equals(c4907m.f23380e.f23394b, "无名路");
            StringBuilder sb2 = new StringBuilder();
            C4907m.b bVar = c4907m.f23378c;
            if (z12) {
                sb2.append(bVar.f23386a);
            } else {
                String strSubstring = bVar.f23386a;
                if (strSubstring != null && strSubstring.length() > 0 && TextUtils.equals("市", strSubstring.substring(strSubstring.length() - 1))) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                }
                sb2.append(c4907m.f23380e.f23394b);
                sb2.append("(");
                sb2.append(strSubstring);
                sb2.append("段)");
                if (sb2.length() > 12) {
                    sb2.delete(11, sb2.length());
                    sb2.append("...");
                }
            }
            this.f25891d.setText(sb2.toString());
            boolean zM22389e = c4907m.m22389e();
            TextView textView = this.f25893f;
            if (zM22389e) {
                textView.setTextColor(Color.parseColor("#D0021B"));
                this.f25894g.setTextColor(Color.parseColor("#D0021B"));
            } else {
                textView.setTextColor(Color.parseColor("#333333"));
                this.f25894g.setTextColor(Color.parseColor("#333333"));
            }
            if (TextUtils.isEmpty(c4907m.f23381f.f23400a) || c4907m.m22390f()) {
                this.f25893f.setVisibility(8);
            } else {
                this.f25893f.setText(String.format("途经时%s", c4907m.f23381f.f23400a));
                this.f25893f.setVisibility(0);
            }
            if (TextUtils.isEmpty(c4907m.f23380e.f23397e) && TextUtils.isEmpty(c4907m.f23380e.f23396d)) {
                this.f25894g.setVisibility(8);
            } else if (TextUtils.isEmpty(c4907m.f23380e.f23396d)) {
                boolean zIsEmpty = TextUtils.isEmpty(c4907m.f23380e.f23397e);
                TextView textView2 = this.f25894g;
                if (zIsEmpty) {
                    C4907m.c cVar = c4907m.f23380e;
                    textView2.setText(String.format("%s %s", cVar.f23396d, cVar.f23397e));
                    this.f25894g.setVisibility(0);
                } else {
                    textView2.setText(c4907m.f23380e.f23397e);
                    this.f25894g.setVisibility(0);
                }
            } else {
                this.f25894g.setText(c4907m.f23380e.f23396d);
                this.f25894g.setVisibility(0);
            }
            this.f25892e.setText(c4907m.f23381f.f23401b);
        }
    }

    public MeteorBubbleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25888a = context;
        m25259a();
    }

    public MeteorBubbleView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f25888a = context;
        m25259a();
    }

    /* JADX INFO: renamed from: a */
    private void m25259a() {
        LayoutInflater layoutInflater = (LayoutInflater) this.f25888a.getSystemService("layout_inflater");
        if (layoutInflater != null) {
            if (this.f25898k) {
                layoutInflater.inflate(C4662R.layout.nsdk_layout_route_guide_pass_meteor_info, this);
            } else {
                layoutInflater.inflate(C4662R.layout.nsdk_layout_rr_navi_pass_meteor_info, this);
            }
        }
        this.f25889b = (LinearLayout) findViewById(C4662R.id.big_weather_container);
        this.f25890c = (ImageView) findViewById(C4662R.id.big_weather_icon);
        this.f25891d = (TextView) findViewById(C4662R.id.city_name);
        this.f25892e = (TextView) findViewById(C4662R.id.temp);
        this.f25893f = (TextView) findViewById(C4662R.id.weather_describe);
        this.f25894g = (TextView) findViewById(C4662R.id.pavement_describe);
        this.f25895h = (LinearLayout) findViewById(C4662R.id.pavement_info);
        this.f25896i = (FrameLayout) findViewById(C4662R.id.small_weather_container);
        this.f25897j = (ImageView) findViewById(C4662R.id.small_weather_icon);
    }

    /* JADX INFO: renamed from: a */
    public Bundle m25262a(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putInt("l", 0);
        bundle.putInt("r", m25261c(z10));
        bundle.putInt(C11807bt.f67031aO, 0);
        bundle.putInt("b", m25260b(z10));
        return bundle;
    }
}
