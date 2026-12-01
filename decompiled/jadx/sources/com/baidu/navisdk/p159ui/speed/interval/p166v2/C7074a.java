package com.baidu.navisdk.p159ui.speed.interval.p166v2;

import android.content.Context;
import android.view.View;
import com.baidu.navisdk.util.common.LogUtil;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.speed.interval.v2.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7074a {

    /* JADX INFO: renamed from: a */
    private View f34506a;

    /* JADX INFO: renamed from: b */
    private View f34507b;

    /* JADX INFO: renamed from: c */
    private View f34508c;

    /* JADX INFO: renamed from: d */
    private View f34509d;

    /* JADX INFO: renamed from: e */
    private View f34510e;

    /* JADX INFO: renamed from: f */
    private View f34511f;

    /* JADX INFO: renamed from: a */
    public void m37773a(Context context, View... viewArr) {
        if (viewArr == null || viewArr.length != 6 || context == null) {
            if (LogUtil.LOGGABLE) {
                C16412h0.m82600a("参数错误");
            }
        } else {
            this.f34510e = viewArr[0];
            this.f34507b = viewArr[1];
            this.f34506a = viewArr[2];
            this.f34508c = viewArr[3];
            this.f34509d = viewArr[4];
            this.f34511f = viewArr[5];
        }
    }
}
