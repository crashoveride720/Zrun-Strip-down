package com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5289c;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.checkpoint.C5290a;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5308a extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private Context f25937a;

    /* JADX INFO: renamed from: b */
    private TextView f25938b;

    /* JADX INFO: renamed from: c */
    private TextView f25939c;

    /* JADX INFO: renamed from: d */
    private TextView f25940d;

    /* JADX INFO: renamed from: e */
    private RelativeLayout f25941e;

    /* JADX INFO: renamed from: f */
    private RelativeLayout f25942f;

    /* JADX INFO: renamed from: g */
    private TextView f25943g;

    public C5308a(Context context) {
        super(context);
        this.f25938b = null;
        this.f25939c = null;
        this.f25940d = null;
        this.f25941e = null;
        this.f25942f = null;
        this.f25943g = null;
        this.f25937a = context;
        m25306a();
    }

    /* JADX INFO: renamed from: a */
    private void m25306a() {
        ((LayoutInflater) this.f25937a.getSystemService("layout_inflater")).inflate(C4662R.layout.nsdk_rr_navi_pass_service_info, this);
        this.f25938b = (TextView) findViewById(C4662R.id.car_service_tx);
        this.f25939c = (TextView) findViewById(C4662R.id.car_remain_dis);
        this.f25940d = (TextView) findViewById(C4662R.id.car_remain_time);
        this.f25941e = (RelativeLayout) findViewById(C4662R.id.add_node_rl);
        this.f25943g = (TextView) findViewById(C4662R.id.car_line);
        this.f25942f = (RelativeLayout) findViewById(C4662R.id.car_service_rl);
    }

    /* JADX INFO: renamed from: b */
    private void m25308b(String str) {
        TextView textView = this.f25940d;
        if (textView == null || str == null) {
            return;
        }
        textView.setText(str);
    }

    /* JADX INFO: renamed from: c */
    private void m25309c(String str) {
        TextView textView = this.f25938b;
        if (textView == null || str == null) {
            return;
        }
        textView.setText(str);
    }

    public int getContentHeight() {
        RelativeLayout relativeLayout = this.f25941e;
        if (relativeLayout != null) {
            return relativeLayout.getMeasuredHeight();
        }
        return 0;
    }

    public Bundle getContentSizeBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt("l", getLeftWidth());
        bundle.putInt("r", getLeftWidth() + getContentWidth());
        bundle.putInt(C11807bt.f67031aO, getContentHeight() + ScreenUtil.getInstance().dip2px(40));
        bundle.putInt("b", getContentHeight());
        LogUtil.m37974e("getContentSizeBundle", "bundle is " + bundle.toString());
        return bundle;
    }

    public int getContentWidth() {
        RelativeLayout relativeLayout = this.f25941e;
        if (relativeLayout != null) {
            return relativeLayout.getMeasuredWidth();
        }
        return 0;
    }

    public Bundle getLeftBundel() {
        Bundle bundle = new Bundle();
        bundle.putInt("l", 0);
        bundle.putInt("r", getLeftWidth());
        bundle.putInt(C11807bt.f67031aO, getContentHeight() + ScreenUtil.getInstance().dip2px(40));
        bundle.putInt("b", getContentHeight());
        return bundle;
    }

    public int getLeftWidth() {
        RelativeLayout relativeLayout = this.f25942f;
        if (relativeLayout != null) {
            return relativeLayout.getMeasuredWidth();
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public void m25310a(C5290a c5290a) {
        if (c5290a != null) {
            m25309c(C5289c.m25150c(c5290a.f25798a));
            m25307a(C5289c.m25146b(c5290a.f25799b));
            m25308b(C5289c.m25149c(c5290a.f25800c));
            RelativeLayout relativeLayout = this.f25941e;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(c5290a.f25802e ? 0 : 8);
            }
            TextView textView = this.f25943g;
            if (textView != null) {
                textView.setVisibility(c5290a.f25802e ? 0 : 8);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m25307a(String str) {
        TextView textView = this.f25939c;
        if (textView == null || str == null) {
            return;
        }
        textView.setText(str);
    }
}
