package com.baidu.navisdk;

import android.app.Activity;
import android.app.ActivityManager;
import android.os.Build;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import java.util.List;
import p387i6.C14495d;

/* JADX INFO: renamed from: com.baidu.navisdk.i */
/* JADX INFO: loaded from: classes2.dex */
public class C4815i {

    /* JADX INFO: renamed from: a */
    private static C4815i f22755a = new C4815i();

    private C4815i() {
    }

    /* JADX INFO: renamed from: b */
    public static C4815i m21698b() {
        if (f22755a == null) {
            f22755a = new C4815i();
        }
        return f22755a;
    }

    /* JADX INFO: renamed from: a */
    public void m21700a(Activity activity) {
        if (Build.VERSION.SDK_INT >= 30) {
            List historicalProcessExitReasons = ((ActivityManager) activity.getApplicationContext().getSystemService("activity")).getHistoricalProcessExitReasons(activity.getApplicationContext().getPackageName(), 0, 1);
            if (historicalProcessExitReasons.size() != 0) {
                int reason = C14495d.m75832a(historicalProcessExitReasons.get(0)).getReason();
                if (reason != 12) {
                    switch (reason) {
                    }
                }
                C7411b.m39083r().m39086a("4.0.25.1742", String.valueOf(C14495d.m75832a(historicalProcessExitReasons.get(0)).getReason()), C14495d.m75832a(historicalProcessExitReasons.get(0)).getDescription() + "");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21701a(String str) {
        if (!C5098a.m23421a()) {
            LogUtil.out("assertInitSuccess", str + "：false");
            C7411b.m39083r().mo21702a("4.0.25.1744", str);
            return;
        }
        LogUtil.out("invoke", str);
    }

    /* JADX INFO: renamed from: a */
    public void m21699a() {
        InterfaceC4733n interfaceC4733nM38000n;
        if (C4820j.m21710e() || (interfaceC4733nM38000n = C7255b0.m38000n()) == null) {
            return;
        }
        interfaceC4733nM38000n.mo21356l();
    }
}
