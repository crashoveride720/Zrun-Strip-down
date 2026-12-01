package com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5289c;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.service.C5297a;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5312e extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private Context f25968a;

    /* JADX INFO: renamed from: b */
    private TextView f25969b;

    /* JADX INFO: renamed from: c */
    private TextView f25970c;

    /* JADX INFO: renamed from: d */
    private TextView f25971d;

    /* JADX INFO: renamed from: e */
    private RelativeLayout f25972e;

    /* JADX INFO: renamed from: f */
    private RelativeLayout f25973f;

    /* JADX INFO: renamed from: g */
    private TextView f25974g;

    public C5312e(Context context) {
        super(context);
        this.f25969b = null;
        this.f25970c = null;
        this.f25971d = null;
        this.f25972e = null;
        this.f25973f = null;
        this.f25974g = null;
        this.f25968a = context;
        m25347a();
    }

    /* JADX INFO: renamed from: a */
    private void m25347a() {
        ((LayoutInflater) this.f25968a.getSystemService("layout_inflater")).inflate(C4662R.layout.nsdk_rr_navi_pass_service_info, this);
        this.f25969b = (TextView) findViewById(C4662R.id.car_service_tx);
        this.f25970c = (TextView) findViewById(C4662R.id.car_remain_dis);
        this.f25971d = (TextView) findViewById(C4662R.id.car_remain_time);
        this.f25972e = (RelativeLayout) findViewById(C4662R.id.add_node_rl);
        this.f25974g = (TextView) findViewById(C4662R.id.car_line);
        this.f25973f = (RelativeLayout) findViewById(C4662R.id.car_service_rl);
    }

    /* JADX INFO: renamed from: b */
    private void m25349b(String str) {
        TextView textView = this.f25971d;
        if (textView == null || str == null) {
            return;
        }
        textView.setText(str);
    }

    /* JADX INFO: renamed from: c */
    private void m25350c(String str) {
        TextView textView = this.f25969b;
        if (textView == null || str == null) {
            return;
        }
        textView.setText(str);
    }

    public int getContentHeight() {
        RelativeLayout relativeLayout = this.f25972e;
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
        RelativeLayout relativeLayout = this.f25972e;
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
        RelativeLayout relativeLayout = this.f25973f;
        if (relativeLayout != null) {
            return relativeLayout.getMeasuredWidth();
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public void m25351a(C5297a c5297a) {
        if (c5297a != null) {
            m25350c(C5289c.m25150c(c5297a.f25868a));
            m25348a(C5289c.m25146b(c5297a.f25869b));
            m25349b(C5289c.m25149c(c5297a.f25870c));
            RelativeLayout relativeLayout = this.f25972e;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(c5297a.f25872e ? 0 : 8);
            }
            TextView textView = this.f25974g;
            if (textView != null) {
                textView.setVisibility(c5297a.f25872e ? 0 : 8);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m25348a(String str) {
        TextView textView = this.f25970c;
        if (textView == null || str == null) {
            return;
        }
        textView.setText(str);
    }
}
