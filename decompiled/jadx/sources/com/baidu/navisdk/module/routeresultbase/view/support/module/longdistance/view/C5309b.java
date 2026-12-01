package com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5289c;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.city.C5292a;
import com.baidu.navisdk.util.jar.JarUtils;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5309b extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private Context f25944a;

    /* JADX INFO: renamed from: b */
    private TextView f25945b;

    /* JADX INFO: renamed from: c */
    private TextView f25946c;

    /* JADX INFO: renamed from: d */
    private TextView f25947d;

    /* JADX INFO: renamed from: e */
    private TextView f25948e;

    /* JADX INFO: renamed from: f */
    private TextView f25949f;

    /* JADX INFO: renamed from: g */
    private TextView f25950g;

    /* JADX INFO: renamed from: h */
    private TextView f25951h;

    /* JADX INFO: renamed from: i */
    private ImageView f25952i;

    /* JADX INFO: renamed from: j */
    private View f25953j;

    /* JADX INFO: renamed from: k */
    private RelativeLayout f25954k;

    /* JADX INFO: renamed from: l */
    private LinearLayout f25955l;

    public C5309b(Context context) {
        super(context);
        this.f25945b = null;
        this.f25946c = null;
        this.f25947d = null;
        this.f25948e = null;
        this.f25949f = null;
        this.f25950g = null;
        this.f25951h = null;
        this.f25954k = null;
        this.f25955l = null;
        this.f25944a = context;
        m25311b();
    }

    /* JADX INFO: renamed from: b */
    private void m25311b() {
        ((LayoutInflater) this.f25944a.getSystemService("layout_inflater")).inflate(C4662R.layout.nsdk_layout_rr_navi_pass_city_info, this);
        this.f25945b = (TextView) findViewById(C4662R.id.pass_city_tx);
        this.f25947d = (TextView) findViewById(C4662R.id.total_dis_tx);
        this.f25948e = (TextView) findViewById(C4662R.id.total_time_tx);
        this.f25949f = (TextView) findViewById(C4662R.id.climate_tx);
        this.f25954k = (RelativeLayout) findViewById(C4662R.id.detail_pass_city_rl);
        this.f25955l = (LinearLayout) findViewById(C4662R.id.short_pass_rl);
        this.f25951h = (TextView) findViewById(C4662R.id.line_tx);
        this.f25946c = (TextView) findViewById(C4662R.id.short_pass_city_tx);
        this.f25953j = (ImageView) findViewById(C4662R.id.climate_img);
        this.f25952i = (ImageView) findViewById(C4662R.id.detail_climate_img);
        this.f25950g = (TextView) findViewById(C4662R.id.temprature_tx);
    }

    /* JADX INFO: renamed from: c */
    private int m25312c(boolean z10) {
        LinearLayout linearLayout;
        RelativeLayout relativeLayout;
        if (z10 && (relativeLayout = this.f25954k) != null) {
            return relativeLayout.getMeasuredHeight();
        }
        if (z10 || (linearLayout = this.f25955l) == null) {
            return 0;
        }
        return linearLayout.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: d */
    private int m25313d(boolean z10) {
        LinearLayout linearLayout;
        RelativeLayout relativeLayout;
        if (z10 && (relativeLayout = this.f25954k) != null) {
            return relativeLayout.getMeasuredWidth();
        }
        if (z10 || (linearLayout = this.f25955l) == null) {
            return 0;
        }
        return linearLayout.getMeasuredWidth();
    }

    /* JADX INFO: renamed from: e */
    private void m25314e(boolean z10) {
        TextView textView = this.f25950g;
        if (textView != null) {
            textView.setVisibility(z10 ? 0 : 8);
        }
        TextView textView2 = this.f25949f;
        if (textView2 != null) {
            textView2.setVisibility(z10 ? 0 : 8);
        }
        TextView textView3 = this.f25951h;
        if (textView3 != null) {
            textView3.setVisibility(z10 ? 0 : 8);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m25315f(String str) {
        TextView textView = this.f25946c;
        if (textView == null || str == null) {
            return;
        }
        textView.setText(str);
    }

    /* JADX INFO: renamed from: a */
    public void m25319a(boolean z10, C5292a c5292a, int i10) {
        if (c5292a == null) {
            return;
        }
        String str = c5292a.f25805a;
        if (z10) {
            m25322c(str);
            m25320b(C5289c.m25146b(c5292a.f25807c));
            m25323d(C5289c.m25152d(c5292a.f25808d));
            m25318a(c5292a.f25811g);
            m25324e(c5292a.f25812h);
            int i11 = i10 % 2;
            RelativeLayout relativeLayout = this.f25954k;
            if (i11 == 0) {
                relativeLayout.setBackgroundDrawable(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_rr_pass_road_right_big));
            } else {
                relativeLayout.setBackgroundDrawable(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_rr_pass_road_left_big));
            }
        } else {
            m25315f(str);
            int i12 = i10 % 2;
            LinearLayout linearLayout = this.f25955l;
            if (i12 == 0) {
                linearLayout.setBackgroundDrawable(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_rr_pass_road_right_small));
            } else {
                linearLayout.setBackgroundDrawable(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_rr_pass_road_left_small));
            }
        }
        m25314e(false);
        m25321b(z10);
    }

    /* JADX INFO: renamed from: c */
    public void m25322c(String str) {
        TextView textView = this.f25945b;
        if (textView == null || str == null) {
            return;
        }
        textView.setText(str);
    }

    /* JADX INFO: renamed from: d */
    public void m25323d(String str) {
        TextView textView = this.f25948e;
        if (textView == null || str == null) {
            return;
        }
        textView.setText(str);
    }

    /* JADX INFO: renamed from: e */
    public void m25324e(String str) {
        TextView textView = this.f25950g;
        if (textView == null || str == null) {
            return;
        }
        textView.setText(str);
    }

    /* JADX INFO: renamed from: a */
    public void m25317a() {
        TextView textView = this.f25951h;
        if (textView != null) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.width = -2;
            this.f25951h.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25318a(String str) {
        TextView textView = this.f25949f;
        if (textView == null || str == null) {
            return;
        }
        textView.setText(str);
    }

    /* JADX INFO: renamed from: a */
    public Bundle m25316a(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putInt("l", 0);
        bundle.putInt("r", m25313d(z10));
        bundle.putInt(C11807bt.f67031aO, 0);
        bundle.putInt("b", m25312c(z10));
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public void m25320b(String str) {
        TextView textView = this.f25947d;
        if (textView == null || str == null) {
            return;
        }
        textView.setText(str);
    }

    /* JADX INFO: renamed from: b */
    public void m25321b(boolean z10) {
        RelativeLayout relativeLayout = this.f25954k;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(z10 ? 0 : 8);
        }
        LinearLayout linearLayout = this.f25955l;
        if (linearLayout != null) {
            linearLayout.setVisibility(z10 ? 8 : 0);
        }
    }
}
