package com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import androidx.appcompat.widget.AppCompatTextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5289c;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.service.C5297a;
import com.baidu.navisdk.util.common.LogUtil;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5311d extends AppCompatTextView {
    public C5311d(Context context) {
        super(context);
        setTextColor(-13400577);
        setGravity(16);
    }

    /* JADX INFO: renamed from: a */
    public void m25345a(C5297a c5297a) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("CarServiceView2", "updateBigLabel: " + c5297a);
        }
        setTextSize(1, 15.0f);
        setBackgroundResource(C4662R.drawable.bnav_long_dis_service_big_label);
        setTypeface(Typeface.defaultFromStyle(1));
        setText(C5289c.m25140a(c5297a.f25869b));
    }

    /* JADX INFO: renamed from: b */
    public void m25346b(C5297a c5297a) {
        setTextSize(1, 10.0f);
        setBackgroundResource(C4662R.drawable.bnav_long_dis_service_small_label);
        setText(C5289c.m25140a(c5297a.f25869b));
    }

    public Bundle getContentSizeBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt("l", 0);
        bundle.putInt("r", getMeasuredWidth());
        bundle.putInt(C11807bt.f67031aO, 0);
        bundle.putInt("b", getMeasuredHeight());
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("CarServiceView2", "getContentSizeBundle: " + bundle.toString());
        }
        return bundle;
    }
}
